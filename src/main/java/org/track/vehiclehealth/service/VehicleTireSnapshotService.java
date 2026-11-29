package org.track.vehiclehealth.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.vehiclehealth.entity.VehicleTireSnapshot;
import org.track.vehiclehealth.repository.VehicleTireSnapshotRepository;

import java.util.List;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class VehicleTireSnapshotService {
    @Inject
    VehicleTireSnapshotRepository vehicleTireSnapshotRepository;

    public List<VehicleTireSnapshot> getTiresBySnapshot(Long snapshotId) {
        throw new UnsupportedOperationException("Stub");
    }

    public VehicleTireSnapshot saveTire(VehicleTireSnapshot tire) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteTire(Long snapshotId, String wheelPosition) {
        throw new UnsupportedOperationException("Stub");
    }
}
