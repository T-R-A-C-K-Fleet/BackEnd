package org.track.tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.locationtech.jts.geom.LineString;
import org.track.user.entity.User;
import org.track.vehicle.entity.Vehicle;

import java.time.Instant;

@Entity
@Table(name = "trips")
@Getter
@Setter
@NoArgsConstructor
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trip_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "driver_user_id")
    private User driver;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;

    @Column(name = "ended_at")
    private Instant endedAt;

    @Column(columnDefinition = "geography(LineString,4326)")
    private LineString route;

    @Column(name = "distance_km")
    private Float distanceKm;

    @Column(name = "max_speed_kmh")
    private Float maxSpeedKmh;

    @Column(name = "avg_speed_kmh")
    private Float avgSpeedKmh;
}
