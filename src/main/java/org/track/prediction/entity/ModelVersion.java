package org.track.prediction.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

@Entity
@Table(name = "model_versions")
@Getter
@Setter
@NoArgsConstructor
public class ModelVersion {

    @Id
    @Column(name = "model_version")
    private String modelVersion;

    @Column(name = "trained_at")
    private Instant trainedAt;

    private String notes;
}
