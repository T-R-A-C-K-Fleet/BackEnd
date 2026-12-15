package org.track.telemetry.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.vehicle.entity.Vehicle;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "telemetry")
@Getter
@Setter
@NoArgsConstructor
@IdClass(Telemetry.TelemetryId.class)
public class Telemetry {

    @Id
    private Instant ts;

    @Id
    @Column(name = "vehicle_id")
    private Integer vehicleId;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", insertable = false, updatable = false)
    private Vehicle vehicle;

    private Float rpm;

    @Column(name = "speed_kmh")
    private Float speedKmh;

    @Column(name = "coolant_c")
    private Float coolantC;

    @Column(name = "engine_load_pct")
    private Float engineLoadPct;

    @Column(name = "throttle_pct")
    private Float throttlePct;

    @Column(name = "intake_temp_c")
    private Float intakeTempC;

    @Column(name = "maf_gps")
    private Float mafGps;

    @Column(name = "fuel_level_pct")
    private Float fuelLevelPct;

    @Column(name = "battery_v")
    private Float batteryV;

    @Getter
    @Setter
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class TelemetryId implements Serializable {
        private Instant ts;
        private Integer vehicleId;
    }
}
