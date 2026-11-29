package org.track.assignment.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.assignment.dto.DriverVehicleAssignmentDTO;

/**
 * Application-service seam for FR-FM-07.
 * This class deliberately has no persistence or authorisation logic yet.
 */
@ApplicationScoped
public class DriverAssignmentService {

    public DriverVehicleAssignmentDTO startAssignment(DriverVehicleAssignmentDTO request) {
        // TODO: Validate Fleet Manager authority, end conflicting active assignments, and persist the history record.
        throw new UnsupportedOperationException("Driver assignment is a scaffold");
    }

    public DriverVehicleAssignmentDTO endAssignment(Long assignmentId) {
        // TODO: Set the end timestamp in UTC and preserve the completed assignment for trip-history access.
        throw new UnsupportedOperationException("Driver assignment is a scaffold");
    }
}
