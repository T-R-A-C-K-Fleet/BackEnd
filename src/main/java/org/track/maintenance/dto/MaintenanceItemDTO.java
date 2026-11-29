package org.track.maintenance.dto;

import java.time.LocalDate;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record MaintenanceItemDTO(Long id, Long recordId, String serviceType, String description,
                                 LocalDate nextDueDate, Integer nextDueOdometerKm) {
}
