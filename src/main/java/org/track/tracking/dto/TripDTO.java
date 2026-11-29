package org.track.tracking.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record TripDTO(Long id, Integer vehicleId, Integer driverUserId, Instant startedAt,
                      Instant endedAt, Float distanceKm, Float maxSpeedKmh, Float avgSpeedKmh) {
}
