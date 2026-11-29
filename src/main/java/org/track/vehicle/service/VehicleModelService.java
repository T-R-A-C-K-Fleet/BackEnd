package org.track.vehicle.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.vehicle.entity.VehicleModel;
import org.track.vehicle.repository.VehicleModelRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class VehicleModelService {
    @Inject
    VehicleModelRepository vehicleModelRepository;

    public List<VehicleModel> getAllModels() {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<VehicleModel> getModelById(Integer id) {
        throw new UnsupportedOperationException("Stub");
    }

    public VehicleModel createModel(VehicleModel model) {
        throw new UnsupportedOperationException("Stub");
    }

    public VehicleModel updateModel(VehicleModel model) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteModel(Integer id) {
        throw new UnsupportedOperationException("Stub");
    }
}
