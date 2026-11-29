package org.track.prediction.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.track.vehicle.entity.Vehicle;

import java.time.Instant;

/** Stored anomaly result for FR-AI-01 and FR-AI-03. */
@Entity
@Table(name = "anomaly_predictions")
@Getter
@Setter
@NoArgsConstructor
public class AnomalyPrediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "anomaly_prediction_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "model_version", nullable = false)
    private ModelVersion modelVersion;

    @Column(name = "observed_at", nullable = false)
    private Instant observedAt;

    @Column(name = "anomaly_score", nullable = false)
    private Float anomalyScore;

    private String explanation;
}
