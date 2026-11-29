package org.track.device.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.device.entity.FirmwareVersion;
import org.track.device.repository.FirmwareVersionRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class FirmwareVersionService {
    @Inject
    FirmwareVersionRepository firmwareVersionRepository;

    public List<FirmwareVersion> getAllFirmwareVersions() {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<FirmwareVersion> getFirmwareVersion(String version) {
        throw new UnsupportedOperationException("Stub");
    }

    public FirmwareVersion createFirmwareVersion(FirmwareVersion version) {
        throw new UnsupportedOperationException("Stub");
    }

    public FirmwareVersion updateFirmwareVersion(FirmwareVersion version) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteFirmwareVersion(String version) {
        throw new UnsupportedOperationException("Stub");
    }
}
