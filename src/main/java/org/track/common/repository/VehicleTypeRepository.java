package org.track.common.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.common.entity.VehicleType;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class VehicleTypeRepository implements PanacheRepository<VehicleType> {
}
