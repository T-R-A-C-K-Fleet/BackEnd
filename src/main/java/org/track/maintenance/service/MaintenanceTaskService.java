package org.track.maintenance.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.maintenance.dto.MaintenanceTaskDTO;

/** Application-service seam for maintenance scheduling and completion. */
@ApplicationScoped
public class MaintenanceTaskService {

    public MaintenanceTaskDTO schedule(MaintenanceTaskDTO request) {
        // TODO: Authorise the Fleet Manager, validate the vehicle and service type, then create a scheduled task.
        throw new UnsupportedOperationException("Maintenance scheduling is a scaffold");
    }

    public MaintenanceTaskDTO complete(Long taskId) {
        // TODO: Transition only eligible tasks to completed and write the completion timestamp in UTC.
        throw new UnsupportedOperationException("Maintenance completion is a scaffold");
    }
}
