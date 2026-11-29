package org.track.dtc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.vehicle.entity.Vehicle;

import java.time.Instant;

@Entity
@Table(name = "dtc_events")
@Getter
@Setter
@NoArgsConstructor
public class DtcEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(nullable = false)
    private Instant ts;

    @ManyToOne
    @JoinColumn(name = "code", nullable = false)
    private DtcCode dtcCode;

    @Column(nullable = false)
    private String status = "unknown";
}
