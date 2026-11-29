package org.track.dtc.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.dtc.entity.DtcCode;
import org.track.dtc.repository.DtcCodeRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class DtcCodeService {
    @Inject
    DtcCodeRepository dtcCodeRepository;

    public List<DtcCode> getAllCodes() {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<DtcCode> getCode(String code) {
        throw new UnsupportedOperationException("Stub");
    }

    public DtcCode createCode(DtcCode code) {
        throw new UnsupportedOperationException("Stub");
    }

    public DtcCode updateCode(DtcCode code) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteCode(String code) {
        throw new UnsupportedOperationException("Stub");
    }
}
