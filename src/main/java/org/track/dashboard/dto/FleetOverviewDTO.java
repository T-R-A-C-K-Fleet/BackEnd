package org.track.dashboard.dto;

/** Read model for the active, idle, faulty, and offline fleet counts required by FR-FM-02. */
public record FleetOverviewDTO(Integer fleetId, long activeVehicles, long idleVehicles,
                               long faultyVehicles, long offlineVehicles) {
}
