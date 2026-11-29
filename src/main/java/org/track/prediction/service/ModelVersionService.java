package org.track.prediction.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.prediction.entity.ModelVersion;
import org.track.prediction.repository.ModelVersionRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class ModelVersionService {
    @Inject
    ModelVersionRepository modelVersionRepository;

    public List<ModelVersion> getAllModelVersions() {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<ModelVersion> getModelVersion(String version) {
        throw new UnsupportedOperationException("Stub");
    }

    public ModelVersion createModelVersion(ModelVersion version) {
        throw new UnsupportedOperationException("Stub");
    }

    public ModelVersion updateModelVersion(ModelVersion version) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteModelVersion(String version) {
        throw new UnsupportedOperationException("Stub");
    }
}
