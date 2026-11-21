package org.track.dtc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dtc_codes")
@Getter
@Setter
@NoArgsConstructor
public class DtcCode {

    @Id
    private String code;

    private String description;
}
