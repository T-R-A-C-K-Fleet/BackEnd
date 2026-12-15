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
                v.getStatus()
        );

    }

    @Override
    public Vehicle toEntity(VehicleDTO dto) {
        if (dto == null) return null;
        Vehicle v = new Vehicle();
        v.setFleet(fleetRepository.findByIdOptional(dto.fleetId())
                .orElseThrow(() -> new NotFoundException("Fleet not found: " + dto.fleetId())));
        v.setModel(vehicleModelRepository.findByIdOptional(dto.modelId())
                .orElseThrow(() -> new NotFoundException("Model not found: " + dto.modelId())));
        v.setCode(dto.code());
        v.setVin(dto.vin());
        v.setPlate(dto.plate());
        v.setWarrantyExpiry(dto.warrantyExpiry());
        if (dto.status() != null) {
            v.setStatus(dto.status());
        }
        return v;
    }



}
