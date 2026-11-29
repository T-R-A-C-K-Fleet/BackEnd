package org.track.alert.mapper;

import org.track.alert.dto.AlertDTO;
import org.track.alert.entity.Alert;
import org.track.common.mapper.EntityMapper;

/** Mapper contract. Relationship lookups and status transitions belong in its future implementation. */
public interface AlertMapper extends EntityMapper<Alert, AlertDTO> {
}
