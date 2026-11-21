package org.track.common.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "fuel_types")
@Getter
@Setter
@NoArgsConstructor
public class FuelType {

    @Id
    @Column(name = "fuel_code")
    private String fuelCode;
}
