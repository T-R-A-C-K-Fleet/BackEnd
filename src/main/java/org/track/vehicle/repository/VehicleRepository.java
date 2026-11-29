package org.track.vehicle.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.vehicle.entity.Vehicle;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VehicleRepository implements PanacheRepositoryBase<Vehicle, Integer> {

    public Optional<Vehicle> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }

    public Optional<Vehicle> findByVin(String vin) {
        return find("vin", vin).firstResultOptional();
    }

    public List<Vehicle> findByFleetId(Integer fleetId) {
        return find("fleet.id", fleetId).list();
    }
}
