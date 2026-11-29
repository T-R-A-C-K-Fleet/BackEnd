package org.track.prediction.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record ModelVersionDTO(String modelVersion, Instant trainedAt, String notes) {
}
