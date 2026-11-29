package org.track.vehiclehealth.dto;

import java.time.Instant;

/**
 * Structural API contract; intentionally contains no application behaviour.
 */
public record VehicleHealthSnapshotDTO(Long id, Integer vehicleId, Instant recordedAt, String source,
                                       Short oilLevelPct, Short oilQualityPct, Short batteryHealthPct,
                                       Short coolantLevelPct, Short brakeConditionPct,
                                       Short airFilterConditionPct, Short suspensionConditionPct,
                                       Float transmissionTempC, Float vibrationMmS,
                                       Integer exhaustEmissionPpm) {
}
