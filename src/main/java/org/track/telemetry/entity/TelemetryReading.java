package org.track.telemetry.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.vehicle.entity.Vehicle;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "telemetry_readings")
@Getter
@Setter
@NoArgsConstructor
@IdClass(TelemetryReading.TelemetryReadingId.class)
public class TelemetryReading {

    @Id
    private Instant ts;

    @Id
    @Column(name = "vehicle_id")
    private Integer vehicleId;

    @Id
    private String pid;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", insertable = false, updatable = false)
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "pid", insertable = false, updatable = false)
    private PidDefinition pidDefinition;

    @Column(nullable = false)
    private Double value;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class TelemetryReadingId implements Serializable {
        private Instant ts;
        private Integer vehicleId;
        private String pid;
    }
}
