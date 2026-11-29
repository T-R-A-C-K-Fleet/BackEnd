package org.track.device.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record DeviceDTO(Integer id, Integer vehicleId, String serial, String firmwareVersion, Instant lastSeenAt) {
}
