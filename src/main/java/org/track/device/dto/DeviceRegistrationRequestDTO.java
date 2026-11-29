package org.track.device.dto;

/**
 * Admin-only registration contract. The device key is write-only and must be hashed before storage.
 * It must never appear in response DTOs, logs, or audit-event metadata.
 */
public record DeviceRegistrationRequestDTO(String serial, String imei, String deviceKey, Integer vehicleId) {
}
