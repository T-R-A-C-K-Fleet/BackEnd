package org.track.vehicle.dto;

import java.time.LocalDate;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record VehicleDTO(Integer id, Integer fleetId, Integer modelId, String code,
                         String vin, String plate, LocalDate warrantyExpiry, String status) {
}
