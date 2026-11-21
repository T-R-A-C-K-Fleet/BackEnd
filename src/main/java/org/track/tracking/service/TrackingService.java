package org.track.tracking.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.tracking.entity.GpsPosition;
import org.track.tracking.entity.Trip;
import org.track.tracking.repository.GpsPositionRepository;
import org.track.tracking.repository.TripRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TrackingService {

    @Inject
    GpsPositionRepository gpsPositionRepository;

    @Inject
    TripRepository tripRepository;

    public List<GpsPosition> getPositionsByVehicleAndTimeRange(Integer vehicleId, Instant start, Instant end) {
        return gpsPositionRepository.findByVehicleIdAndTsBetween(vehicleId, start, end);
    }

    @Transactional
    public GpsPosition savePosition(GpsPosition position) {
        gpsPositionRepository.persist(position);
        return position;
    }

    public List<Trip> getAllTrips() {
        return tripRepository.listAll();
    }

    public Optional<Trip> getTripById(Long id) {
        return tripRepository.findByIdOptional(id);
    }

    public List<Trip> getTripsByVehicle(Integer vehicleId) {
        return tripRepository.findByVehicleIdOrderByStartedAtDesc(vehicleId);
    }

    @Transactional
    public Trip createTrip(Trip trip) {
        tripRepository.persist(trip);
        return trip;
    }

    @Transactional
    public Trip updateTrip(Trip trip) {
        return tripRepository.getEntityManager().merge(trip);
    }
}
