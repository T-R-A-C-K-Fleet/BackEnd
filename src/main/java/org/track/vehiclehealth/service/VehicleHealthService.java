package org.track.vehiclehealth.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.vehiclehealth.entity.VehicleHealthSnapshot;
import org.track.vehiclehealth.repository.VehicleHealthSnapshotRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VehicleHealthService {

    @Inject
    VehicleHealthSnapshotRepository snapshotRepository;

    public List<VehicleHealthSnapshot> getAllSnapshots() {
        return snapshotRepository.listAll();
    }

    public Optional<VehicleHealthSnapshot> getSnapshotById(Long id) {
        return snapshotRepository.findByIdOptional(id);
    }

    public List<VehicleHealthSnapshot> getSnapshotsByVehicle(Integer vehicleId) {
        return snapshotRepository.findByVehicleIdOrderByRecordedAtDesc(vehicleId);
    }

    @Transactional
    public VehicleHealthSnapshot createSnapshot(VehicleHealthSnapshot snapshot) {
        snapshotRepository.persist(snapshot);
        return snapshot;
    }

    @Transactional
    public VehicleHealthSnapshot updateSnapshot(VehicleHealthSnapshot snapshot) {
        return snapshotRepository.getEntityManager().merge(snapshot);
    }

    @Transactional
    public boolean deleteSnapshot(Long id) {
        return snapshotRepository.deleteById(id);
    }
}
