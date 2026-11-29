package org.track.device.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.vehicle.entity.Vehicle;

import java.time.Instant;

@Entity
@Table(name = "devices")
@Getter
@Setter
@NoArgsConstructor
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "device_id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "vehicle_id", unique = true)
    private Vehicle vehicle;

    @Column(nullable = false, unique = true)
    private String serial;

    @ManyToOne
    @JoinColumn(name = "firmware")
    private FirmwareVersion firmware;

    @Column(name = "last_seen_at")
    private Instant lastSeenAt;
}
