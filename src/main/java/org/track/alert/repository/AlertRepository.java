package org.track.alert.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.alert.entity.Alert;

import java.util.List;

@ApplicationScoped
public class AlertRepository implements PanacheRepository<Alert> {

    public List<Alert> findByVehicleIdOrderByCreatedAtDesc(Integer vehicleId) {
        return find("vehicle.id = ?1 order by createdAt desc", vehicleId).list();
    }

    public List<Alert> findByStatusOrderByCreatedAtDesc(String status) {
        return find("status = ?1 order by createdAt desc", status).list();
    }
}
