package org.track.prediction.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.prediction.entity.ModelVersion;

/**
 * Repository type declaration only.
 */
@ApplicationScoped
public class ModelVersionRepository implements PanacheRepository<ModelVersion> {
}
