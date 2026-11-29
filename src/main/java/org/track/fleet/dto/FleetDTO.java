package org.track.fleet.dto;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record FleetDTO(Integer id, String code, String name) {
}
