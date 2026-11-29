package org.track.device.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.device.dto.DeviceDTO;
import org.track.device.entity.Device;

/** Mapper contract. Firmware and vehicle references must be resolved safely by the implementation. */
public interface DeviceMapper extends EntityMapper<Device, DeviceDTO> {
}
