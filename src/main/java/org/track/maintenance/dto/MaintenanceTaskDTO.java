package org.track.maintenance.dto;

import java.time.Instant;

/** Structural contract for scheduling and completing a maintenance task. */
public record MaintenanceTaskDTO(Long id, Integer vehicleId, String serviceType, String status,
                                 Instant scheduledFor, Instant completedAt, String notes) {
}
