package org.track.fleet.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.fleet.entity.Fleet;

import java.util.Optional;

@ApplicationScoped
public class FleetRepository implements PanacheRepository<Fleet> {

    public Optional<Fleet> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }
}
