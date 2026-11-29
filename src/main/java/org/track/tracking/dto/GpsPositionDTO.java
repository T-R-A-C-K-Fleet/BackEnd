package org.track.tracking.dto;

import java.time.Instant;

/**
 * Structural API contract. Coordinates are represented plainly for the REST boundary.
 */
public record GpsPositionDTO(Instant ts, Integer vehicleId, Double latitude, Double longitude,
                             Float speedKmh, Float headingDeg, Float altitudeM, Float hdop,
                             Short satellites) {
}
