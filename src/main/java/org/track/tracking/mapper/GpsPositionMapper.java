package org.track.tracking.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.tracking.dto.GpsPositionDTO;
import org.track.tracking.entity.GpsPosition;

/** Mapper contract for GPS positions. Timestamp values remain UTC at this backend boundary. */
public interface GpsPositionMapper extends EntityMapper<GpsPosition, GpsPositionDTO> {
}
