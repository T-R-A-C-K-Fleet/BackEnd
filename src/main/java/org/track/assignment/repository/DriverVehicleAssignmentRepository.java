package org.track.assignment.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.assignment.entity.DriverVehicleAssignment;

/** Persistence adapter scaffold for current and historical driver assignments. */
@ApplicationScoped
public class DriverVehicleAssignmentRepository implements PanacheRepository<DriverVehicleAssignment> {
}
