package org.track.dtc.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record DtcEventDTO(Long id, Integer vehicleId, Instant ts, String code, String status) {
}
