package org.track.alert.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record AlertDTO(Long id, Integer vehicleId, String alertType, String severity, String title,
                       String message, String status, String sourceType, String sourceReference,
                       Instant createdAt, Instant acknowledgedAt, Integer acknowledgedByUserId,
                       Instant resolvedAt, Integer resolvedByUserId) {
}
