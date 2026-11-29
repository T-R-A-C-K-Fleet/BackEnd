package org.track.dashboard.dto;

import java.time.Instant;

/** Read model for map and driver live-status views. All timestamps remain UTC at the API boundary. */
public record VehicleLiveStatusDTO(Integer vehicleId, String state, Float speedKmh, Float coolantC,
                                   Float fuelLevelPct, Float batteryV, Double latitude, Double longitude,
                                   Instant observedAt) {
}
