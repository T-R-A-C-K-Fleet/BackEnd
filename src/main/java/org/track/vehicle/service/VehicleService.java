package org.track.vehicle.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.track.vehicle.entity.Vehicle;
import org.track.vehicle.repository.VehicleRepository;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VehicleService {

    @Inject
    VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.listAll();
    }

    public Optional<Vehicle> getVehicleById(Integer id) {
        return vehicleRepository.findByIdOptional(id);
    }

    public Optional<Vehicle> getVehicleByCode(String code) {
        return vehicleRepository.findByCode(code);
    }

    public List<Vehicle> getVehiclesByFleet(Integer fleetId) {
        return vehicleRepository.findByFleetId(fleetId);
    }

    @Transactional
    public Vehicle createVehicle(Vehicle vehicle) {
        vehicleRepository.persist(vehicle);
        return vehicle;
    }

    @Transactional
    public Vehicle updateVehicle(Vehicle vehicle) {
        return vehicleRepository.getEntityManager().merge(vehicle);
    }

    @Transactional
    public boolean deleteVehicle(Integer id) {
        return vehicleRepository.deleteById(id);
    }
}
