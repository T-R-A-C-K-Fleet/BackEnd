package org.track.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transmissions")
@Getter
@Setter
@NoArgsConstructor
public class Transmission {

    @Id
    @Column(name = "transmission_code")
    private String transmissionCode;
}
