package org.track.tracking.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.locationtech.jts.geom.Point;
import org.track.vehicle.entity.Vehicle;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "gps_positions")
@Getter
@Setter
@NoArgsConstructor
@IdClass(GpsPosition.GpsPositionId.class)
public class GpsPosition {

    @Id
    private Instant ts;

    @Id
    @Column(name = "vehicle_id")
    private Integer vehicleId;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", insertable = false, updatable = false)
    private Vehicle vehicle;

    @Column(nullable = false, columnDefinition = "geography(Point,4326)")
    private Point geom;

    @Column(name = "speed_kmh")
    private Float speedKmh;

    @Column(name = "heading_deg")
    private Float headingDeg;

    @Column(name = "altitude_m")
    private Float altitudeM;

    private Float hdop;

    private Short satellites;

    @Getter
    @Setter
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class GpsPositionId implements Serializable {
        private Instant ts;
        private Integer vehicleId;
    }
}
