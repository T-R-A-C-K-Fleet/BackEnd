package org.track.assignment.dto;

import java.time.Instant;

/** Structural contract for a driver-to-vehicle assignment and its history. */
public record DriverVehicleAssignmentDTO(Long id, Integer driverUserId, Integer vehicleId,
                                         Instant startedAt, Instant endedAt) {
}
