package org.track.vehicle.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.common.entity.FuelType;
import org.track.common.entity.Transmission;
import org.track.common.entity.VehicleType;

@Entity
@Table(name = "vehicle_models")
@Getter
@Setter
@NoArgsConstructor
public class VehicleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "model_id")
    private Integer id;

    @Column(nullable = false)
    private String make;

    @Column(nullable = false)
    private String model;

    @Column(name = "model_year", nullable = false)
    private Short modelYear;

    @ManyToOne
    @JoinColumn(name = "vehicle_type", nullable = false)
    private VehicleType vehicleType;

    @ManyToOne
    @JoinColumn(name = "fuel_type", nullable = false)
    private FuelType fuelType;

    @ManyToOne
    @JoinColumn(name = "transmission", nullable = false)
    private Transmission transmission;

    @Column(name = "engine_size_cc")
    private Integer engineSizeCc;
}
