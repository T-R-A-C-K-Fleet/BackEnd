package org.track.vehiclehealth.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.vehiclehealth.entity.VehicleTireSnapshot;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class VehicleTireSnapshotRepository implements PanacheRepository<VehicleTireSnapshot> {
}
