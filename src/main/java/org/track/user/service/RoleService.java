package org.track.user.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.track.user.entity.Role;
import org.track.user.repository.RoleRepository;

import java.util.List;
import java.util.Optional;

/**
 * Service contract placeholder; CRUD behaviour is deliberately not implemented.
 */
@ApplicationScoped
public class RoleService {
    @Inject
    RoleRepository roleRepository;

    public List<Role> getAllRoles() {
        throw new UnsupportedOperationException("Stub");
    }

    public Optional<Role> getRoleById(Short id) {
        throw new UnsupportedOperationException("Stub");
    }

    public Role createRole(Role role) {
        throw new UnsupportedOperationException("Stub");
    }

    public Role updateRole(Role role) {
        throw new UnsupportedOperationException("Stub");
    }

    public boolean deleteRole(Short id) {
        throw new UnsupportedOperationException("Stub");
    }
}
