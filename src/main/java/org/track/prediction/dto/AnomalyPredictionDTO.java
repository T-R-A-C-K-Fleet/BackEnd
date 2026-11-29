package org.track.prediction.dto;

import java.time.Instant;

/** Structural API representation of a model-produced anomaly score. */
public record AnomalyPredictionDTO(Long id, Integer vehicleId, String modelVersion, Instant observedAt,
                                   Float anomalyScore, String explanation) {
}
