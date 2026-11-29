package org.track.vehicle.dto;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record VehicleModelDTO(Integer id, String make, String model, Short modelYear,
                              String vehicleType, String fuelType, String transmission,
                              Integer engineSizeCc) {
}
