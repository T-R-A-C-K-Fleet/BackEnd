package org.track.telemetry.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.telemetry.entity.PidDefinition;
import org.track.telemetry.repository.PidDefinitionRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class PidDefinitionService {
    @Inject
    PidDefinitionRepository pidDefinitionRepository;

    public List<PidDefinition> getAllPidDefinitions() {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<PidDefinition> getPidDefinition(String pid) {
        throw new UnsupportedOperationException("Stub");
    }

    public PidDefinition createPidDefinition(PidDefinition definition) {
        throw new UnsupportedOperationException("Stub");
    }

    public PidDefinition updatePidDefinition(PidDefinition definition) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deletePidDefinition(String pid) {
        throw new UnsupportedOperationException("Stub");
    }
}
