package org.track.fleet.dto;

import org.track.telemetry.dto.TelemetryLiveFrame;

import java.util.List;

public record FleetTelemetryOverviewDTO(Integer fleetId, List<TelemetryLiveFrame> vehicles) {
}
