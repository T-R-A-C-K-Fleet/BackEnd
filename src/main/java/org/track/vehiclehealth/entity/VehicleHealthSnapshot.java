package org.track.vehiclehealth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;
import org.track.vehicle.entity.Vehicle;

import java.time.Instant;

@Entity
@Table(name = "vehicle_health_snapshots")
@Getter
@Setter
@NoArgsConstructor
public class VehicleHealthSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "snapshot_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Generated(event = EventType.INSERT)
    @Column(name = "recorded_at", nullable = false, insertable = false, updatable = false)
    private Instant recordedAt;

    @Column(nullable = false)
    private String source = "inspection";

    @Column(name = "oil_level_pct")
    private Short oilLevelPct;

    @Column(name = "oil_quality_pct")
    private Short oilQualityPct;

    @Column(name = "battery_health_pct")
    private Short batteryHealthPct;

    @Column(name = "coolant_level_pct")
    private Short coolantLevelPct;

    @Column(name = "brake_condition_pct")
    private Short brakeConditionPct;

    @Column(name = "air_filter_condition_pct")
    private Short airFilterConditionPct;

    @Column(name = "suspension_condition_pct")
    private Short suspensionConditionPct;

    @Column(name = "transmission_temp_c")
    private Float transmissionTempC;

    @Column(name = "vibration_mm_s")
    private Float vibrationMmS;

    @Column(name = "exhaust_emission_ppm")
    private Integer exhaustEmissionPpm;
}
