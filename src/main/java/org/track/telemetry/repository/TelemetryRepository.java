package org.track.telemetry.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.telemetry.entity.Telemetry;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TelemetryRepository implements PanacheRepositoryBase<Telemetry, Telemetry.TelemetryId> {

    public List<Telemetry> findByVehicleIdAndTsBetween(Integer vehicleId, Instant start, Instant end) {
        return find("vehicleId = ?1 and ts between ?2 and ?3 order by ts desc", vehicleId, start, end).list();
    }

    public Optional<Telemetry> findLatestByVehicleId(Integer vehicleId) {
        return find("vehicleId = ?1 order by ts desc", vehicleId).firstResultOptional();
    }
}
