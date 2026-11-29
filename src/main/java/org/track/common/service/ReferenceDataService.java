package org.track.common.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.common.entity.Component;
import org.track.common.entity.FuelType;
import org.track.common.entity.Transmission;
import org.track.common.entity.VehicleType;
import org.track.common.repository.ComponentRepository;
import org.track.common.repository.FuelTypeRepository;
import org.track.common.repository.TransmissionRepository;
import org.track.common.repository.VehicleTypeRepository;

import java.util.List;

/**
 * Read-only reference-data contract placeholder; lookup behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class ReferenceDataService {
    @Inject
    ComponentRepository componentRepository;
    @Inject
    FuelTypeRepository fuelTypeRepository;
    @Inject
    TransmissionRepository transmissionRepository;
    @Inject
    VehicleTypeRepository vehicleTypeRepository;

    public List<Component> getComponents() {
        throw new UnsupportedOperationException("Stub");
    }

    public List<FuelType> getFuelTypes() {
        throw new UnsupportedOperationException("Stub");
    }

    public List<Transmission> getTransmissions() {
        throw new UnsupportedOperationException("Stub");
    }

    public List<VehicleType> getVehicleTypes() {
        throw new UnsupportedOperationException("Stub");
    }
}
