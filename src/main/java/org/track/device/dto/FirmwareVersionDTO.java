package org.track.device.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record FirmwareVersionDTO(String version, Instant releasedAt, String notes) {
}
