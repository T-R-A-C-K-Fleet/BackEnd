package org.track.telemetry.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.telemetry.entity.TelemetryReading;
import org.track.telemetry.repository.TelemetryReadingRepository;

import java.time.Instant;
import java.util.List;

/**
 * Service contract placeholder; ingestion and query behaviour are deliberately not implemented.
 */
@ApplicationScoped
public class TelemetryReadingService {
    @Inject
    TelemetryReadingRepository telemetryReadingRepository;

    public List<TelemetryReading> getReadings(Integer vehicleId, Instant start, Instant end, List<String> pids) {
        throw new UnsupportedOperationException("Stub");
    }

    public List<TelemetryReading> getLatestReadings(Integer vehicleId, List<String> pids) {
        throw new UnsupportedOperationException("Stub");
    }

    public TelemetryReading saveReading(TelemetryReading reading) {
        throw new UnsupportedOperationException("Stub");
    }
}
