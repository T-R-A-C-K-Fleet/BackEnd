package org.track.prediction.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record RulPredictionDTO(Instant ts, Integer vehicleId, String component, Float predictedRulS,
                               Float confidence, String modelVersion) {
}
