package org.track.telemetry.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pid_definitions")
@Getter
@Setter
@NoArgsConstructor
public class PidDefinition {

    @Id
    private String pid;

    @Column(nullable = false)
    private String name;

    private String unit;
}
