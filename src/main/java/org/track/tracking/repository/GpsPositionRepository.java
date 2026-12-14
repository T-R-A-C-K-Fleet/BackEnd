package org.track.tracking.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.tracking.entity.GpsPosition;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class GpsPositionRepository implements PanacheRepositoryBase<GpsPosition, GpsPosition.GpsPositionId> {

    public List<GpsPosition> findByVehicleIdAndTsBetween(Integer vehicleId, Instant start, Instant end) {
        return find("vehicleId = ?1 and ts between ?2 and ?3 order by ts desc", vehicleId, start, end).list();
    }

    public Optional<GpsPosition> findByVehicleIdAndTs(Integer vehicleId, Instant ts) {
        return find("vehicleId = ?1 and ts = ?2", vehicleId, ts).firstResultOptional();
    }
}
