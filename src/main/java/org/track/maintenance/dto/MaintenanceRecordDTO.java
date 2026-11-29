package org.track.maintenance.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record MaintenanceRecordDTO(Long id, Integer vehicleId, String eventType, LocalDate performedOn,
                                   Integer odometerKm, BigDecimal cost, Integer providerId, String notes) {
}
