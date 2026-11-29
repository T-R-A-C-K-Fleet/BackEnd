package org.track.dtc.dto;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record DtcFreezeFrameValueDTO(Long eventId, String pid, Double value) {
}
