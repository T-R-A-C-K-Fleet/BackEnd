package org.track.telemetry.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.track.fleet.service.FleetPolicy;
import org.track.telemetry.dto.TelemetryIngestRequest;
import org.track.telemetry.dto.TelemetryLiveFrame;
import org.track.telemetry.entity.Telemetry;
import org.track.telemetry.repository.TelemetryRepository;
import org.track.tracking.entity.GpsPosition;
import org.track.tracking.repository.GpsPositionRepository;
import org.track.vehicle.entity.Vehicle;
import org.track.vehicle.repository.VehicleRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TelemetryService {

    private static final GeometryFactory GEOMETRY_FACTORY = new GeometryFactory(new PrecisionModel(), 4326);

    private final TelemetryRepository telemetryRepository;
    private final VehicleRepository vehicleRepository;
    private final FleetPolicy fleetPolicy;
    private final Event<TelemetryLiveFrame> telemetryEvents;
    private final GpsPositionRepository gpsPositionRepository;

    @Inject
    public TelemetryService(TelemetryRepository telemetryRepository,
                            VehicleRepository vehicleRepository,
                            FleetPolicy fleetPolicy,
                            Event<TelemetryLiveFrame> telemetryEvents,
                            GpsPositionRepository gpsPositionRepository) {
        this.telemetryRepository = telemetryRepository;
        this.vehicleRepository = vehicleRepository;
        this.fleetPolicy = fleetPolicy;
        this.telemetryEvents = telemetryEvents;
        this.gpsPositionRepository = gpsPositionRepository;
    }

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

    @Transactional
    public TelemetryLiveFrame ingest(TelemetryIngestRequest request) {
        Vehicle vehicle = vehicleRepository.findByVin(request.vin())
                .orElseThrow(() -> new NotFoundException("Vehicle with VIN " + request.vin() + " was not found"));

        Telemetry telemetry = new Telemetry();
        telemetry.setTs(request.capturedAt());
        telemetry.setVehicleId(vehicle.getId());
        telemetry.setSpeedKmh(request.speedKph().floatValue());
        telemetryRepository.persist(telemetry);

        Point point = GEOMETRY_FACTORY.createPoint(
                new Coordinate(request.longitude().doubleValue(), request.latitude().doubleValue()));
        GpsPosition gpsPosition = new GpsPosition();
        gpsPosition.setTs(request.capturedAt());
        gpsPosition.setVehicleId(vehicle.getId());
        gpsPosition.setGeom(point);
        gpsPosition.setSpeedKmh(request.speedKph().floatValue());
        gpsPositionRepository.persist(gpsPosition);

        TelemetryLiveFrame frame = new TelemetryLiveFrame(
                vehicle.getFleet().getId(),
                vehicle.getId(),
                vehicle.getVin(),
                vehicle.getPlate(),
                request.capturedAt(),
                request.speedKph(),
                request.latitude(),
                request.longitude(),
                fleetPolicy.classifySpeedState(request.speedKph()));
        telemetryEvents.fire(frame);
        return frame;
    }

    @Transactional
    public List<TelemetryLiveFrame> getLatestFleetSnapshot(Integer fleetId) {
        return vehicleRepository.findByFleetId(fleetId).stream()
                .map(vehicle -> telemetryRepository.findLatestByVehicleId(vehicle.getId())
                        .map(telemetry -> toLiveFrame(vehicle, telemetry,
                                gpsPositionRepository.findByVehicleIdAndTs(vehicle.getId(), telemetry.getTs()))))
                .flatMap(Optional::stream)
                .toList();
    }

    private TelemetryLiveFrame toLiveFrame(Vehicle vehicle, Telemetry telemetry, Optional<GpsPosition> gpsPosition) {
        BigDecimal speedKph = telemetry.getSpeedKmh() == null
                ? null
                : BigDecimal.valueOf(telemetry.getSpeedKmh().doubleValue());
        Point point = gpsPosition.map(GpsPosition::getGeom).orElse(null);
        BigDecimal latitude = point == null ? null : BigDecimal.valueOf(point.getY());
        BigDecimal longitude = point == null ? null : BigDecimal.valueOf(point.getX());
        return new TelemetryLiveFrame(
                vehicle.getFleet().getId(),
                vehicle.getId(),
                vehicle.getVin(),
                vehicle.getPlate(),
                telemetry.getTs(),
                speedKph,
                latitude,
                longitude,
                speedKph == null ? null : fleetPolicy.classifySpeedState(speedKph));
    }
}
