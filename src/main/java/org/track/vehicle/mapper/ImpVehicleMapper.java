package org.track.vehicle.mapper;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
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


        )



    }


}
