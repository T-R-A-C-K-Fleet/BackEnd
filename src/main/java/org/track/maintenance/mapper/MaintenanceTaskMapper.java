package org.track.maintenance.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.maintenance.dto.MaintenanceTaskDTO;
import org.track.maintenance.entity.MaintenanceTask;

/** Mapper contract. The implementation must resolve vehicle and service-type references. */
public interface MaintenanceTaskMapper extends EntityMapper<MaintenanceTask, MaintenanceTaskDTO> {
}
