package org.track.assignment.mapper;

import org.track.assignment.dto.DriverVehicleAssignmentDTO;
import org.track.assignment.entity.DriverVehicleAssignment;
import org.track.common.mapper.EntityMapper;

/** Mapper contract. The implementation must validate that the user has the Driver role. */
public interface DriverVehicleAssignmentMapper extends EntityMapper<DriverVehicleAssignment, DriverVehicleAssignmentDTO> {
}
