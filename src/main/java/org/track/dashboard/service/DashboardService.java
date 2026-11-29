package org.track.dashboard.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.dashboard.dto.FleetOverviewDTO;
import org.track.dashboard.dto.VehicleLiveStatusDTO;

/** Query-service seam for role-limited driver and fleet dashboards. */
@ApplicationScoped
public class DashboardService {

    public FleetOverviewDTO getFleetOverview(Integer fleetId) {
        // TODO: Aggregate state counts from the latest status of only authorised fleet vehicles.
        throw new UnsupportedOperationException("Fleet overview is a scaffold");
    }

    public VehicleLiveStatusDTO getVehicleLiveStatus(Integer vehicleId) {
        // TODO: Resolve the latest telemetry and GPS position, enforce vehicle scope, and handle offline devices.
        throw new UnsupportedOperationException("Vehicle live status is a scaffold");
    }
}
