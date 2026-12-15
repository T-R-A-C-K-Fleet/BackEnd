package org.track.vehicle.mapper;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import org.track.fleet.repository.FleetRepository;
import org.track.vehicle.dto.VehicleDTO;
import org.track.vehicle.entity.Vehicle;
import org.track.vehicle.repository.VehicleModelRepository;

@ApplicationScoped
public class ImpVehicleMapper implements VehicleMapper{


    @Inject
    FleetRepository fleetRepository;


    @Inject
    VehicleModelRepository vehicleModelRepository;



    @Override
    public VehicleDTO toDto(Vehicle v){
        if (v == null) return null;
        return new VehicleDTO(
                v.getId(),
                v.getFleet().getId(),
                v.getModel().getId(),
                v.getCode(),
                v.getVin(),
                v.getPlate(),
                v.getWarrantyExpiry(),
                v.getStatus());
    }

    @Override
    public Vehicle toEntity(VehicleDTO dto) {
        if (dto == null) return null;

        Vehicle vehicle = new Vehicle();
        vehicle.setId(dto.id());
        vehicle.setFleet(fleetRepository.findByIdOptional(dto.fleetId())
                .orElseThrow(() -> new NotFoundException("Fleet " + dto.fleetId() + " was not found")));
        vehicle.setModel(vehicleModelRepository.findByIdOptional(dto.modelId())
                .orElseThrow(() -> new NotFoundException("Vehicle model " + dto.modelId() + " was not found")));
        vehicle.setCode(dto.code());
        vehicle.setVin(dto.vin());
        vehicle.setPlate(dto.plate());
        vehicle.setWarrantyExpiry(dto.warrantyExpiry());
        vehicle.setStatus(dto.status());
        return vehicle;
    }
}
