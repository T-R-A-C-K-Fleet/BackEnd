package org.track.device.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "firmware_versions")
@Getter
@Setter
@NoArgsConstructor
public class FirmwareVersion {

    @Id
    @Column(name = "version")
    private String version;

    @Column(name = "released_at")
    private Instant releasedAt;

    private String notes;
}
