package org.track.device.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.device.dto.DeviceRegistrationRequestDTO;

/** Application-service seam for FR-ADM-03 device installation, replacement, and deactivation. */
@ApplicationScoped
public class DeviceLifecycleService {

    public void register(DeviceRegistrationRequestDTO request) {
        // TODO: Validate unique serial and IMEI, hash the device key, record the Admin audit event, and persist an active device.
        throw new UnsupportedOperationException("Device lifecycle is a scaffold");
    }

    public void deactivate(Integer deviceId) {
        // TODO: Revoke future device authentication, preserve history, clear active installation safely, and emit an audit event.
        throw new UnsupportedOperationException("Device lifecycle is a scaffold");
    }
}
