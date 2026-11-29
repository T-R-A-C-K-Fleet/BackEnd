package org.track.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
