package org.track.vehicle.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.vehicle.entity.VehicleModel;

@ApplicationScoped
public class VehicleModelRepository implements PanacheRepository<VehicleModel> {
}
