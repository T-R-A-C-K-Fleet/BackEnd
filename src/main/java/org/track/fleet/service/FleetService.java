package org.track.fleet.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.track.fleet.dto.FleetTelemetryOverviewDTO;
import org.track.fleet.entity.Fleet;
import org.track.fleet.repository.FleetRepository;
import org.track.telemetry.service.TelemetryService;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class FleetService {

    @Inject
    FleetRepository fleetRepository;

    @Inject
    TelemetryService telemetryService;

    public List<Fleet> getAllFleets() {
        return fleetRepository.listAll();
    }

    public Optional<Fleet> getFleetById(Integer id) {
        return fleetRepository.findByIdOptional(id);
    }

    public Optional<Fleet> getFleetByCode(String code) {
        return fleetRepository.findByCode(code);
    }

    public FleetTelemetryOverviewDTO getTelemetryOverview(Integer fleetId) {
        fleetRepository.findByIdOptional(fleetId)
                .orElseThrow(() -> new NotFoundException("Fleet " + fleetId + " was not found"));
        return new FleetTelemetryOverviewDTO(fleetId, telemetryService.getLatestFleetSnapshot(fleetId));
    }

    @Transactional
    public Fleet createFleet(Fleet fleet) {
        fleetRepository.persist(fleet);
        return fleet;
    }

    @Transactional
    public Fleet updateFleet(Fleet fleet) {
        return fleetRepository.getEntityManager().merge(fleet);
    }

    @Transactional
    public boolean deleteFleet(Integer id) {
        return fleetRepository.deleteById(id);
    }
}
