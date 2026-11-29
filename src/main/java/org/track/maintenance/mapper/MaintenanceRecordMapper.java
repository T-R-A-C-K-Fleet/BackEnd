package org.track.maintenance.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.maintenance.dto.MaintenanceRecordDTO;
import org.track.maintenance.entity.MaintenanceRecord;

/** Mapper contract. Vehicle and provider references must be validated before persistence. */
public interface MaintenanceRecordMapper extends EntityMapper<MaintenanceRecord, MaintenanceRecordDTO> {
}
