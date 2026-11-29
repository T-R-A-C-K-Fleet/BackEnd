package org.track.prediction.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.common.entity.Component;
import org.track.vehicle.entity.Vehicle;

import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "rul_predictions")
@Getter
@Setter
@NoArgsConstructor
@IdClass(RulPrediction.RulPredictionId.class)
public class RulPrediction {

    @Id
    private Instant ts;

    @Id
    @Column(name = "vehicle_id")
    private Integer vehicleId;

    @Id
    private String component = "engine";

    @ManyToOne
    @JoinColumn(name = "vehicle_id", insertable = false, updatable = false)
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "component", insertable = false, updatable = false)
    private Component componentEntity;

    @Column(name = "predicted_rul_s", nullable = false)
    private Float predictedRulS;

    private Float confidence;

    @ManyToOne
    @JoinColumn(name = "model_version")
    private ModelVersion modelVersion;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class RulPredictionId implements Serializable {
        private Instant ts;
        private Integer vehicleId;
        private String component;
    }
}
