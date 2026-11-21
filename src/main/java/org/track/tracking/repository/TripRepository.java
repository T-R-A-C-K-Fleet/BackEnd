package org.track.tracking.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.tracking.entity.Trip;

import java.util.List;

@ApplicationScoped
public class TripRepository implements PanacheRepository<Trip> {

    public List<Trip> findByVehicleIdOrderByStartedAtDesc(Integer vehicleId) {
        return find("vehicle.id = ?1 order by startedAt desc", vehicleId).list();
    }

    public List<Trip> findByDriverIdOrderByStartedAtDesc(Integer driverId) {
        return find("driver.id = ?1 order by startedAt desc", driverId).list();
    }
}
