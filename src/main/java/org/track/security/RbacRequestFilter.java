package org.track.security;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.util.Locale;
import java.util.Set;

/**
 * Central route-policy enforcement for the three roles stored by the application.
 *
 * This filter provides role checks only. Fleet/vehicle/assignment data scoping must still
 * be checked against the authenticated identity in resource/service code.
 */
@Provider
@Priority(Priorities.AUTHENTICATION)
public class RbacRequestFilter implements ContainerRequestFilter {

    private static final Set<String> PUBLIC_PATHS = Set.of(
            "/api/auth/login",
            "/api/auth/password-reset"
    );

    private static final Set<String> PUBLIC_PREFIXES = Set.of(
            "/api/fleet-edits"
    );

    private static final Set<String> ADMIN_ONLY_PREFIXES = Set.of(
            "/api/users",
            "/api/roles",
            "/api/devices",
            "/api/firmware-versions",
            "/api/model-versions"
    );

    private static final Set<String> DRIVER_PREFIXES = Set.of(
            "/api/notifications",
            "/api/tracking",
            "/api/dashboard/vehicles/"
    );

    @Inject
    SecurityIdentity identity;

    @Override
    public void filter(ContainerRequestContext requestContext) {
        String path = requestContext.getUriInfo().getPath();
        if (!path.startsWith("/")) {
            path = "/" + path;
        }

        if (PUBLIC_PATHS.contains(path)
                || startsWithAny(path, PUBLIC_PREFIXES)
                || isNonApiDocumentationPath(path)) {
            return;
        }

        if (!path.startsWith("/api/")) {
            return;
        }

        if (identity.isAnonymous()) {
            abort(requestContext, 401, "Authentication is required");
            return;
        }

        if (identity.hasRole("admin")) {
            return;
        }

        if (identity.hasRole("fleet_manager")) {
            if (startsWithAny(path, ADMIN_ONLY_PREFIXES)) {
                abort(requestContext, 403, "Admin role is required");
            }
            return;
        }

        if (identity.hasRole("driver")) {
            if (!startsWithAny(path, DRIVER_PREFIXES)
                    && !isDriverTelemetryRead(path)
                    && !isReadOnlyReferenceData(path)
                    && !isReadOnlyFleetContext(path)) {
                abort(requestContext, 403, "This operation is not available to the driver role");
            }
            return;
        }

        abort(requestContext, 403, "No supported application role is assigned");
    }

    private boolean isNonApiDocumentationPath(String path) {
        String lower = path.toLowerCase(Locale.ROOT);
        return lower.equals("/q")
                || lower.startsWith("/q/")
                || lower.equals("/openapi")
                || lower.startsWith("/swagger");
    }

    private boolean isReadOnlyReferenceData(String path) {
        return path.startsWith("/api/reference-data/");
    }

    private boolean isReadOnlyFleetContext(String path) {
        return path.startsWith("/api/fleets/")
                || path.equals("/api/fleets");
    }

    private boolean isDriverTelemetryRead(String path) {
        return path.startsWith("/api/telemetry/readings/")
                || path.startsWith("/api/tracking/positions/vehicle/");
    }

    private boolean startsWithAny(String path, Set<String> prefixes) {
        for (String prefix : prefixes) {
            if (path.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    private void abort(ContainerRequestContext requestContext, int status, String message) {
        requestContext.abortWith(Response.status(status)
                .entity(java.util.Map.of("error", message))
                .build());
    }
}
