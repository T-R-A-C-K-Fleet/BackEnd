package org.track.fleet.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "fleets")
@Getter
@Setter
@NoArgsConstructor
public class Fleet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fleet_id")
    private Integer id;

    @Column(nullable = false, unique = true)
    private String code;

    private String name;
}
