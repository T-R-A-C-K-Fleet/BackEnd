package org.track.dtc.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.dtc.entity.DtcFreezeFrameValue;
import org.track.dtc.repository.DtcFreezeFrameValueRepository;

import java.util.List;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class DtcFreezeFrameService {
    @Inject
    DtcFreezeFrameValueRepository dtcFreezeFrameValueRepository;

    public List<DtcFreezeFrameValue> getValuesByEvent(Long eventId) {
        throw new UnsupportedOperationException("Stub");
    }

    public DtcFreezeFrameValue saveValue(DtcFreezeFrameValue value) {
        throw new UnsupportedOperationException("Stub");
    }
}
