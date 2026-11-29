package org.track.fleet.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.fleet.entity.Fleet;

import java.util.Optional;

@ApplicationScoped
public class FleetRepository implements PanacheRepositoryBase<Fleet, Integer> {

    public Optional<Fleet> findByCode(String code) {
        return find("code", code).firstResultOptional();
    }
}
