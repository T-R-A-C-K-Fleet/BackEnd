package org.track.tracking.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.tracking.dto.TripDTO;
import org.track.tracking.entity.Trip;

/** Mapper contract. Driver and vehicle IDs require relationship resolution by the implementation. */
public interface TripMapper extends EntityMapper<Trip, TripDTO> {
}
