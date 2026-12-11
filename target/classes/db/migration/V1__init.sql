-- =====================================================================
-- Fleet management: CLOUD schema (normalized, 3NF)
-- PostgreSQL 16 + TimescaleDB + PostGIS
--
-- Layout
--   0. Lookup / reference tables
--   1. Relational core
--   2. Time-series (TimescaleDB hypertables)
--   3. Geospatial (PostGIS)
--   4. Convenience views
--
-- Normalization rules applied
--   * Attributes that describe a MODEL (type, fuel, transmission, engine,
--     year) live on vehicle_models, not on every vehicle row (3NF).
--   * Free-text values that repeat (service type, component, provider,
--     firmware, ML model version, DTC description) are lookup tables with
--     a foreign key, so there is one spelling and one place to edit.
--   * Multi-valued facts get their own rows (a maintenance visit can have
--     several service items; a DTC can have several freeze-frame values;
--     a health snapshot can record per-wheel tyre pressures).
--   * Schemaless JSONB blobs are replaced by key/value rows validated
--     against pid_definitions.
--   * Small CLOSED sets that drive application logic (status, event_type,
--     DTC status, source, geofence kind) stay as CHECK constraints.
--
-- Notes
--   * All timestamps are TIMESTAMPTZ, stored in UTC.
--   * Hypertable primary keys include the vehicle and ts so that a Pi
--     re-sending a batch is harmless:
--         INSERT ... ON CONFLICT (vehicle_id, ts) DO NOTHING
--   * Hypertables may reference regular tables via FK, but nothing can
--     reference a hypertable.
-- =====================================================================

CREATE EXTENSION IF NOT EXISTS timescaledb;
CREATE EXTENSION IF NOT EXISTS postgis;

CREATE DOMAIN pct AS SMALLINT CHECK (VALUE BETWEEN 0 AND 100);

-- ---------------------------------------------------------------------
-- 0. LOOKUP / REFERENCE TABLES
-- ---------------------------------------------------------------------

CREATE TABLE vehicle_types (type_code TEXT PRIMARY KEY);
INSERT INTO vehicle_types VALUES ('Car'),('SUV'),('Van'),('Truck'),('Bus'),('Motorcycle');

CREATE TABLE fuel_types (fuel_code TEXT PRIMARY KEY);
INSERT INTO fuel_types VALUES ('Petrol'),('Diesel'),('Electric'),('Hybrid');

CREATE TABLE transmissions (transmission_code TEXT PRIMARY KEY);
INSERT INTO transmissions VALUES ('Manual'),('Automatic');

-- Extend as needed: 'tyres', 'battery', 'air_filter', ...
CREATE TABLE service_types (service_type TEXT PRIMARY KEY);
INSERT INTO service_types VALUES ('oil_change'),('brakes'),('tyres'),('battery');

-- Components an RUL model can predict for
CREATE TABLE components (component TEXT PRIMARY KEY);
INSERT INTO components VALUES ('engine');

-- Workshops / mechanics that perform maintenance
CREATE TABLE service_providers (
                                   provider_id  INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                   name         TEXT NOT NULL UNIQUE
);

CREATE TABLE firmware_versions (
                                   version      TEXT PRIMARY KEY,
                                   released_at  TIMESTAMPTZ,
                                   notes        TEXT
);

CREATE TABLE model_versions (
                                model_version  TEXT PRIMARY KEY,
                                trained_at     TIMESTAMPTZ,
                                notes          TEXT
);

-- OBD2 PID catalogue. The dedicated columns in `telemetry` correspond to
-- the first nine rows; any other PID goes into telemetry_readings.
CREATE TABLE pid_definitions (
                                 pid   TEXT PRIMARY KEY,            -- hex, e.g. '0C'
                                 name  TEXT NOT NULL,
                                 unit  TEXT
);
INSERT INTO pid_definitions (pid, name, unit) VALUES
                                                  ('04', 'engine_load',          '%'),
                                                  ('05', 'coolant_temp',         'C'),
                                                  ('0C', 'rpm',                  'rpm'),
                                                  ('0D', 'speed',                'km/h'),
                                                  ('0F', 'intake_air_temp',      'C'),
                                                  ('10', 'maf_rate',             'g/s'),
                                                  ('11', 'throttle_position',    '%'),
                                                  ('2F', 'fuel_level',           '%'),
                                                  ('42', 'control_module_volts', 'V');

-- Diagnostic trouble code catalogue (P0301 -> "Cylinder 1 misfire").
-- description is nullable: the ingest job should upsert unknown or
-- manufacturer-specific codes here so the FK on dtc_events never blocks an insert.
CREATE TABLE dtc_codes (
                           code         TEXT PRIMARY KEY,
                           description  TEXT
);

-- ---------------------------------------------------------------------
-- 1. RELATIONAL CORE
-- ---------------------------------------------------------------------

CREATE TABLE fleets (
                        fleet_id   INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        code       TEXT NOT NULL UNIQUE,                 -- 'F01'
                        name       TEXT
);

-- Users and role-based access control (RBAC).
-- Many-to-one: each user holds a single role; each role can have many users.
CREATE TABLE roles (
                       role_id    SMALLINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       role_name  TEXT NOT NULL UNIQUE
                           CHECK (role_name IN ('driver', 'fleet_manager', 'admin'))
);
INSERT INTO roles (role_name) VALUES ('driver'), ('fleet_manager'), ('admin');

CREATE TABLE users (
                       user_id        INTEGER  GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       role_id        SMALLINT NOT NULL REFERENCES roles(role_id) ON DELETE RESTRICT,
                       fleet_id       INTEGER  REFERENCES fleets(fleet_id) ON DELETE SET NULL, -- NULL allowed for global admins
                       full_name      TEXT     NOT NULL,
                       email          TEXT     NOT NULL UNIQUE,
                       password_hash  TEXT     NOT NULL, -- store an Argon2id/bcrypt hash, never a plaintext password
                       is_active      BOOLEAN  NOT NULL DEFAULT TRUE,
                       created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX users_role_idx  ON users (role_id);
CREATE INDEX users_fleet_idx ON users (fleet_id);

-- Facts that are the same for every vehicle of this model.
CREATE TABLE vehicle_models (
                                model_id        INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                make            TEXT     NOT NULL,
                                model           TEXT     NOT NULL,
                                model_year      SMALLINT NOT NULL CHECK (model_year BETWEEN 1950 AND 2100),
                                vehicle_type    TEXT     NOT NULL REFERENCES vehicle_types(type_code),
                                fuel_type       TEXT     NOT NULL REFERENCES fuel_types(fuel_code),
                                transmission    TEXT     NOT NULL REFERENCES transmissions(transmission_code),
                                engine_size_cc  INTEGER  CHECK (engine_size_cc IS NULL OR engine_size_cc > 0),
                                CHECK (fuel_type <> 'Electric' OR engine_size_cc IS NULL),
                                UNIQUE NULLS NOT DISTINCT
                                    (make, model, model_year, fuel_type, transmission, engine_size_cc)
);

CREATE TABLE vehicles (
                          vehicle_id       INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          fleet_id         INTEGER NOT NULL REFERENCES fleets(fleet_id),
                          model_id         INTEGER NOT NULL REFERENCES vehicle_models(model_id),
                          code             TEXT NOT NULL UNIQUE,           -- human-readable ID, e.g. 'V001'
                          vin              TEXT UNIQUE,                    -- readable over OBD2 (Mode 09, PID 02)
                          plate            TEXT,
                          warranty_expiry  DATE,
                          status           TEXT NOT NULL DEFAULT 'active'
                              CHECK (status IN ('active','in_service','retired')),
                          created_at       TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX vehicles_fleet_idx ON vehicles (fleet_id);
CREATE INDEX vehicles_model_idx ON vehicles (model_id);

-- Persistent alert history for DTCs, anomalies, RUL warnings, and other events.
-- source_type/source_reference identify the originating record without an FK:
-- TimescaleDB hypertables (such as rul_predictions) cannot be referenced by FK.
CREATE TABLE alerts (
                        alert_id                BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        vehicle_id              INTEGER NOT NULL REFERENCES vehicles(vehicle_id) ON DELETE CASCADE,
                        alert_type              TEXT NOT NULL
                            CHECK (alert_type IN (
                                                  'anomaly', 'rul_warning', 'dtc',
                                                  'maintenance_due', 'device_offline', 'other'
                                )),
                        severity                TEXT NOT NULL DEFAULT 'medium'
                            CHECK (severity IN ('low', 'medium', 'high', 'critical')),
                        title                   TEXT NOT NULL,
                        message                 TEXT NOT NULL,
                        status                  TEXT NOT NULL DEFAULT 'open'
                            CHECK (status IN ('open', 'acknowledged', 'resolved', 'dismissed')),
                        source_type             TEXT,       -- e.g. 'dtc_event', 'rul_prediction', 'anomaly_model'
                        source_reference        TEXT,       -- ID/key of source record; intentionally not an FK
                        created_at              TIMESTAMPTZ NOT NULL DEFAULT now(),
                        acknowledged_at         TIMESTAMPTZ,
                        acknowledged_by_user_id INTEGER REFERENCES users(user_id) ON DELETE SET NULL,
                        resolved_at             TIMESTAMPTZ,
                        resolved_by_user_id     INTEGER REFERENCES users(user_id) ON DELETE SET NULL,
                        CHECK (status <> 'acknowledged' OR acknowledged_at IS NOT NULL),
                        CHECK (status NOT IN ('resolved', 'dismissed') OR resolved_at IS NOT NULL)
);
CREATE INDEX alerts_vehicle_created_idx ON alerts (vehicle_id, created_at DESC);
CREATE INDEX alerts_status_severity_idx ON alerts (status, severity, created_at DESC);
CREATE INDEX alerts_acknowledged_by_idx ON alerts (acknowledged_by_user_id);
CREATE INDEX alerts_resolved_by_idx     ON alerts (resolved_by_user_id);
CREATE INDEX alerts_open_source_idx
    ON alerts (source_type, source_reference)
    WHERE status IN ('open', 'acknowledged');

-- One Raspberry Pi per vehicle
CREATE TABLE devices (
                         device_id     INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         vehicle_id    INTEGER UNIQUE REFERENCES vehicles(vehicle_id) ON DELETE SET NULL, -- NULL = unassigned
                         serial        TEXT NOT NULL UNIQUE,
                         firmware      TEXT REFERENCES firmware_versions(version),
                         last_seen_at  TIMESTAMPTZ                        -- heartbeat cache, updated on every sync
);

-- Component condition that OBD2 CANNOT read (oil, brakes, tyres, filters...).
-- One row per check, so you keep history.
CREATE TABLE vehicle_health_snapshots (
                                          snapshot_id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                          vehicle_id               INTEGER NOT NULL REFERENCES vehicles(vehicle_id) ON DELETE CASCADE,
                                          recorded_at              TIMESTAMPTZ NOT NULL DEFAULT now(),
                                          source                   TEXT NOT NULL DEFAULT 'inspection'
                                              CHECK (source IN ('inspection','sensor','manual')),
                                          oil_level_pct            pct,
                                          oil_quality_pct          pct,
                                          battery_health_pct       pct,
                                          coolant_level_pct        pct,
                                          brake_condition_pct      pct,
                                          air_filter_condition_pct pct,
                                          suspension_condition_pct pct,
                                          transmission_temp_c      REAL,
                                          vibration_mm_s           REAL,
                                          exhaust_emission_ppm     INTEGER
);
CREATE INDEX health_vehicle_time_idx
    ON vehicle_health_snapshots (vehicle_id, recorded_at DESC);

-- Per-wheel tyre pressures belonging to a health snapshot (supports 2, 4, or 6+ wheel vehicles)
CREATE TABLE vehicle_tire_snapshots (
                                        snapshot_id     BIGINT NOT NULL REFERENCES vehicle_health_snapshots(snapshot_id) ON DELETE CASCADE,
                                        wheel_position  TEXT   NOT NULL
                                            CHECK (wheel_position IN ('FL','FR','RL','RR','RL_INNER','RR_INNER','SPARE')),
                                        pressure_psi    REAL   NOT NULL CHECK (pressure_psi >= 0),
                                        tread_depth_mm  REAL   CHECK (tread_depth_mm IS NULL OR tread_depth_mm >= 0),
                                        PRIMARY KEY (snapshot_id, wheel_position)
);

-- One row per visit / event. Counters (Previous_Breakdowns, Service_History,
-- Accident_History) are derived with COUNT(), never stored.
CREATE TABLE maintenance_records (
                                     record_id     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                     vehicle_id    INTEGER NOT NULL REFERENCES vehicles(vehicle_id),
                                     event_type    TEXT NOT NULL
                                         CHECK (event_type IN ('service','repair','inspection','breakdown','accident')),
                                     performed_on  DATE NOT NULL,
                                     odometer_km   INTEGER CHECK (odometer_km IS NULL OR odometer_km >= 0),
                                     cost          NUMERIC(10,2) CHECK (cost IS NULL OR cost >= 0), -- total for the visit
                                     provider_id   INTEGER REFERENCES service_providers(provider_id),
                                     notes         TEXT
);
CREATE INDEX maint_vehicle_date_idx ON maintenance_records (vehicle_id, performed_on DESC);
CREATE INDEX maint_provider_idx     ON maintenance_records (provider_id);

-- What was actually done during a visit (a visit can include several line items,
-- even of the same service_type), plus when that specific job is next due.
CREATE TABLE maintenance_items (
                                   item_id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                   record_id             BIGINT NOT NULL REFERENCES maintenance_records(record_id) ON DELETE CASCADE,
                                   service_type          TEXT   NOT NULL REFERENCES service_types(service_type),
                                   description           TEXT,
                                   next_due_date         DATE,
                                   next_due_odometer_km  INTEGER CHECK (next_due_odometer_km IS NULL OR next_due_odometer_km >= 0)
);
CREATE INDEX maint_items_record_idx ON maintenance_items (record_id);
CREATE INDEX maint_items_type_idx   ON maintenance_items (service_type);

-- OBD2 diagnostic trouble codes. Low volume -> normal table.
CREATE TABLE dtc_events (
                            event_id    BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            vehicle_id  INTEGER NOT NULL REFERENCES vehicles(vehicle_id),
                            ts          TIMESTAMPTZ NOT NULL,
                            code        TEXT NOT NULL REFERENCES dtc_codes(code),
                            status      TEXT NOT NULL DEFAULT 'unknown'
                                CHECK (status IN ('stored','pending','permanent','unknown')),
                            UNIQUE (vehicle_id, code, ts)
);
CREATE INDEX dtc_vehicle_time_idx ON dtc_events (vehicle_id, ts DESC);
CREATE INDEX dtc_code_idx         ON dtc_events (code);

-- Freeze-frame values captured when the code was set (replaces the JSONB column)
CREATE TABLE dtc_freeze_frame_values (
                                         event_id  BIGINT NOT NULL REFERENCES dtc_events(event_id) ON DELETE CASCADE,
                                         pid       TEXT   NOT NULL REFERENCES pid_definitions(pid),
                                         value     DOUBLE PRECISION NOT NULL,
                                         PRIMARY KEY (event_id, pid)
);

-- ---------------------------------------------------------------------
-- 2. TIME-SERIES (TimescaleDB)
-- ---------------------------------------------------------------------

-- Hot-path OBD2 readings: the nine PIDs polled constantly stay as columns
CREATE TABLE telemetry (
                           ts               TIMESTAMPTZ NOT NULL,
                           vehicle_id       INTEGER     NOT NULL REFERENCES vehicles(vehicle_id),
                           rpm              REAL,       -- PID 0C
                           speed_kmh        REAL,       -- PID 0D
                           coolant_c        REAL,       -- PID 05
                           engine_load_pct  REAL,       -- PID 04
                           throttle_pct     REAL,       -- PID 11
                           intake_temp_c    REAL,       -- PID 0F
                           maf_gps          REAL,       -- PID 10 (g/s)
                           fuel_level_pct   REAL,       -- PID 2F
                           battery_v        REAL,       -- PID 42
                           PRIMARY KEY (vehicle_id, ts)
);

SELECT create_hypertable('telemetry', 'ts', chunk_time_interval => INTERVAL '1 day');

ALTER TABLE telemetry SET (
    timescaledb.compress,
    timescaledb.compress_segmentby = 'vehicle_id',
    timescaledb.compress_orderby   = 'ts DESC'
    );
SELECT add_compression_policy('telemetry', INTERVAL '7 days');
SELECT add_retention_policy('telemetry', INTERVAL '1 year');

-- Any other PID, one row per reading (replaces telemetry.extra JSONB)
CREATE TABLE telemetry_readings (
                                    ts          TIMESTAMPTZ NOT NULL,
                                    vehicle_id  INTEGER     NOT NULL REFERENCES vehicles(vehicle_id),
                                    pid         TEXT        NOT NULL REFERENCES pid_definitions(pid),
                                    value       DOUBLE PRECISION NOT NULL,
                                    PRIMARY KEY (vehicle_id, pid, ts)
);

SELECT create_hypertable('telemetry_readings', 'ts', chunk_time_interval => INTERVAL '1 day');

ALTER TABLE telemetry_readings SET (
    timescaledb.compress,
    timescaledb.compress_segmentby = 'vehicle_id, pid',
    timescaledb.compress_orderby   = 'ts DESC'
    );
SELECT add_compression_policy('telemetry_readings', INTERVAL '7 days');
SELECT add_retention_policy('telemetry_readings', INTERVAL '1 year');

-- Pre-aggregated 1-minute rollup for dashboards
CREATE MATERIALIZED VIEW telemetry_1min
WITH (timescaledb.continuous) AS
SELECT
    time_bucket('1 minute', ts)  AS bucket,
    vehicle_id,
    avg(rpm)                     AS avg_rpm,
    max(rpm)                     AS max_rpm,
    avg(speed_kmh)               AS avg_speed_kmh,
    max(speed_kmh)               AS max_speed_kmh,
    max(coolant_c)               AS max_coolant_c,
    avg(engine_load_pct)         AS avg_load_pct,
    min(battery_v)               AS min_battery_v,
    count(*)                     AS samples
FROM telemetry
GROUP BY bucket, vehicle_id
    WITH NO DATA;

SELECT add_continuous_aggregate_policy('telemetry_1min',
                                       start_offset      => INTERVAL '1 hour',
                                       end_offset        => INTERVAL '1 minute',
                                       schedule_interval => INTERVAL '1 minute');

-- Model OUTPUT: predicted remaining useful life.
CREATE TABLE rul_predictions (
                                 ts              TIMESTAMPTZ NOT NULL,
                                 vehicle_id      INTEGER     NOT NULL REFERENCES vehicles(vehicle_id),
                                 component       TEXT        NOT NULL DEFAULT 'engine' REFERENCES components(component),
                                 predicted_rul_s REAL        NOT NULL,
                                 confidence      REAL,
                                 model_version   TEXT        REFERENCES model_versions(model_version),
                                 PRIMARY KEY (vehicle_id, component, ts)
);
SELECT create_hypertable('rul_predictions', 'ts', chunk_time_interval => INTERVAL '7 days');

ALTER TABLE rul_predictions SET (
    timescaledb.compress,
    timescaledb.compress_segmentby = 'vehicle_id, component',
    timescaledb.compress_orderby   = 'ts DESC'
    );
SELECT add_compression_policy('rul_predictions', INTERVAL '14 days');
SELECT add_retention_policy('rul_predictions', INTERVAL '2 years');

-- ---------------------------------------------------------------------
-- 3. GEOSPATIAL (PostGIS, with TimescaleDB for the time dimension)
-- ---------------------------------------------------------------------

CREATE TABLE gps_positions (
                               ts           TIMESTAMPTZ NOT NULL,
                               vehicle_id   INTEGER     NOT NULL REFERENCES vehicles(vehicle_id),
                               geom         GEOGRAPHY(Point, 4326) NOT NULL,
                               speed_kmh    REAL,
                               heading_deg  REAL,
                               altitude_m   REAL,
                               hdop         REAL,          -- GPS fix quality; filter out bad fixes with this
                               satellites   SMALLINT,
                               PRIMARY KEY (vehicle_id, ts)
);
SELECT create_hypertable('gps_positions', 'ts', chunk_time_interval => INTERVAL '1 day');
CREATE INDEX gps_positions_geom_idx ON gps_positions USING GIST (geom);

ALTER TABLE gps_positions SET (
    timescaledb.compress,
    timescaledb.compress_segmentby = 'vehicle_id',
    timescaledb.compress_orderby   = 'ts DESC'
    );
SELECT add_compression_policy('gps_positions', INTERVAL '7 days');
SELECT add_retention_policy('gps_positions', INTERVAL '1 year');

-- Insert example (longitude FIRST, then latitude):
--   ST_SetSRID(ST_MakePoint(lon, lat), 4326)::geography

CREATE TABLE trips (
                       trip_id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       vehicle_id      INTEGER NOT NULL REFERENCES vehicles(vehicle_id),
                       driver_user_id  INTEGER REFERENCES users(user_id) ON DELETE SET NULL,
                       started_at      TIMESTAMPTZ NOT NULL,
                       ended_at        TIMESTAMPTZ,
                       route           GEOGRAPHY(LineString, 4326),     -- built from gps_positions when the trip closes
                       distance_km     REAL CHECK (distance_km IS NULL OR distance_km >= 0),
                       max_speed_kmh   REAL CHECK (max_speed_kmh IS NULL OR max_speed_kmh >= 0),
                       avg_speed_kmh   REAL CHECK (avg_speed_kmh IS NULL OR avg_speed_kmh >= 0),
                       CHECK (ended_at IS NULL OR ended_at >= started_at)
);
CREATE INDEX trips_vehicle_time_idx ON trips (vehicle_id, started_at DESC);
CREATE INDEX trips_driver_time_idx  ON trips (driver_user_id, started_at DESC);
CREATE INDEX trips_route_idx        ON trips USING GIST (route);

-- ---------------------------------------------------------------------
-- 4. CONVENIENCE VIEWS
-- ---------------------------------------------------------------------

-- The old flat `vehicles` shape, rebuilt from the normalized tables
CREATE VIEW vehicle_details AS
SELECT v.vehicle_id, v.fleet_id, v.code, v.vin, v.plate, v.status,
       v.warranty_expiry, v.created_at,
       m.make, m.model, m.model_year, m.vehicle_type, m.fuel_type,
       m.transmission, m.engine_size_cc
FROM vehicles v
         JOIN vehicle_models m USING (model_id);

CREATE VIEW trips_with_endpoints AS
SELECT t.*,
       ST_StartPoint(t.route::geometry)::geography AS start_point,
    ST_EndPoint(t.route::geometry)::geography   AS end_point
FROM trips t;

-- Latest known position per vehicle (bounded to the last 24h so TimescaleDB
-- prunes older compressed chunks on live map refreshes)
CREATE VIEW vehicle_latest_position AS
SELECT v.vehicle_id, v.code, p.ts, p.geom, p.speed_kmh, p.heading_deg
FROM vehicles v
         CROSS JOIN LATERAL (
    SELECT g.ts, g.geom, g.speed_kmh, g.heading_deg
    FROM gps_positions g
    WHERE g.vehicle_id = v.vehicle_id
      AND g.ts > now() - INTERVAL '24 hours'
        ORDER BY g.ts DESC
        LIMIT 1
        ) p;