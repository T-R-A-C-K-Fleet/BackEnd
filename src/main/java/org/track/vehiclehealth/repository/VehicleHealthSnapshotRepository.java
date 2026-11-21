package org.track.vehiclehealth.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.vehiclehealth.entity.VehicleHealthSnapshot;

import java.util.List;

@ApplicationScoped
public class VehicleHealthSnapshotRepository implements PanacheRepository<VehicleHealthSnapshot> {

    public List<VehicleHealthSnapshot> findByVehicleIdOrderByRecordedAtDesc(Integer vehicleId) {
        return find("vehicle.id = ?1 order by recordedAt desc", vehicleId).list();
    }
}
