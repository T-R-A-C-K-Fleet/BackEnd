INSERT INTO fleets (fleet_id, code, name)
    OVERRIDING SYSTEM VALUE VALUES (1, 'F01', 'Cairo Demo Fleet');

INSERT INTO vehicle_models (model_id, make, model, model_year, vehicle_type, fuel_type, transmission, engine_size_cc)
    OVERRIDING SYSTEM VALUE VALUES (1, 'Toyota', 'Hilux', 2023, 'Truck', 'Diesel', 'Manual', 2400);

INSERT INTO vehicles (vehicle_id, fleet_id, model_id, code, vin, plate, status)
    OVERRIDING SYSTEM VALUE VALUES
                                (1, 1, 1, 'V001', 'VIN00000000000001', 'ABC-101', 'active'),
                                (2, 1, 1, 'V002', 'VIN00000000000002', 'ABC-102', 'active'),
                                (3, 1, 1, 'V003', 'VIN00000000000003', 'ABC-103', 'active');

INSERT INTO devices (device_id, vehicle_id, serial)
    OVERRIDING SYSTEM VALUE VALUES
                                (1, 1, 'PI-001'),
                                (2, 2, 'PI-002'),
                                (3, 3, 'PI-003');