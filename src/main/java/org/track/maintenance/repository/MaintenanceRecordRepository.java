package org.track.maintenance.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.maintenance.entity.MaintenanceRecord;

import java.util.List;

@ApplicationScoped
public class MaintenanceRecordRepository implements PanacheRepository<MaintenanceRecord> {

    public List<MaintenanceRecord> findByVehicleIdOrderByPerformedOnDesc(Integer vehicleId) {
        return find("vehicle.id = ?1 order by performedOn desc", vehicleId).list();
    }
}
