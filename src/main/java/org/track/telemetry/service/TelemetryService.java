package org.track.telemetry.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.telemetry.entity.Telemetry;
import org.track.telemetry.repository.TelemetryRepository;

import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class TelemetryService {

    @Inject
    TelemetryRepository telemetryRepository;

    public List<Telemetry> getAllTelemetry() {
        return telemetryRepository.listAll();
    }

    public List<Telemetry> getTelemetryByVehicleAndTimeRange(Integer vehicleId, Instant start, Instant end) {
        return telemetryRepository.findByVehicleIdAndTsBetween(vehicleId, start, end);
    }

    @Transactional
    public Telemetry saveTelemetry(Telemetry telemetry) {
        telemetryRepository.persist(telemetry);
        return telemetry;
    }
}
