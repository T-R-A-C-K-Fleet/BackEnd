package org.track.tracking.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.tracking.entity.GpsPosition;

import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class GpsPositionRepository implements PanacheRepository<GpsPosition> {

    public List<GpsPosition> findByVehicleIdAndTsBetween(Integer vehicleId, Instant start, Instant end) {
        return find("vehicleId = ?1 and ts between ?2 and ?3 order by ts desc", vehicleId, start, end).list();
    }
}
