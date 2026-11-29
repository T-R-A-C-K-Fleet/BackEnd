package org.track.vehicle.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.vehicle.dto.VehicleDTO;
import org.track.vehicle.entity.Vehicle;

/** Mapper contract. Fleet and model IDs must be resolved and authorised by the implementation. */
public interface VehicleMapper extends EntityMapper<Vehicle, VehicleDTO> {
}
