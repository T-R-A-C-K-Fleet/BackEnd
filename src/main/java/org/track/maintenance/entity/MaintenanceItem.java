package org.track.maintenance.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "maintenance_items")
@Getter
@Setter
@NoArgsConstructor
public class MaintenanceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "record_id", nullable = false)
    private MaintenanceRecord record;

    @ManyToOne
    @JoinColumn(name = "service_type", nullable = false)
    private ServiceType serviceType;

    private String description;

    @Column(name = "next_due_date")
    private LocalDate nextDueDate;

    @Column(name = "next_due_odometer_km")
    private Integer nextDueOdometerKm;
}
