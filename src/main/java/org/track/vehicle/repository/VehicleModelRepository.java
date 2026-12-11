package org.track.vehicle.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.vehicle.entity.VehicleModel;

@ApplicationScoped
public class VehicleModelRepository implements PanacheRepositoryBase<VehicleModel, Integer> {

}
