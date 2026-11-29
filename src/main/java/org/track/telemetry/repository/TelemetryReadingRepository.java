package org.track.telemetry.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.telemetry.entity.TelemetryReading;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class TelemetryReadingRepository implements PanacheRepository<TelemetryReading> {
}
