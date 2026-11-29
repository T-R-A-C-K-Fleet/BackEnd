package org.track.dtc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
