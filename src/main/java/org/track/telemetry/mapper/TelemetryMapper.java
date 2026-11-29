package org.track.telemetry.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.telemetry.dto.TelemetryReadingDTO;
import org.track.telemetry.entity.TelemetryReading;

/** Mapper contract for telemetry readings. Units and PID definitions require lookup during implementation. */
public interface TelemetryMapper extends EntityMapper<TelemetryReading, TelemetryReadingDTO> {
}
