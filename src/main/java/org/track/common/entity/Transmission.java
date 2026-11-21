package org.track.common.entity;

import jakarta.persistence.*;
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
