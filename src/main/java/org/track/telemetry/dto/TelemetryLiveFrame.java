package org.track.telemetry.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record TelemetryLiveFrame(
        Integer fleetId,
        Integer vehicleId,
        String vin,
        String registrationNumber,
        Instant capturedAt,
        BigDecimal speedKph,
        BigDecimal latitude,
        BigDecimal longitude,
        String speedState) {
}
