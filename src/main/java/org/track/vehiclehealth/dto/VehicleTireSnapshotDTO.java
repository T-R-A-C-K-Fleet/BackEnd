package org.track.vehiclehealth.dto;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record VehicleTireSnapshotDTO(Long snapshotId, String wheelPosition, Float pressurePsi, Float treadDepthMm) {
}
