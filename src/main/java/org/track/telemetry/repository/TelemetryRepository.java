package org.track.telemetry.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.telemetry.entity.Telemetry;

import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class TelemetryRepository implements PanacheRepository<Telemetry> {

    public List<Telemetry> findByVehicleIdAndTsBetween(Integer vehicleId, Instant start, Instant end) {
        return find("vehicleId = ?1 and ts between ?2 and ?3 order by ts desc", vehicleId, start, end).list();
    }
}
