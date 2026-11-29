package org.track.maintenance.controller;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.maintenance.dto.MaintenanceTaskDTO;

/** Endpoint declarations for FR-FM-09 maintenance actions. */
@Path("/api/maintenance-tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MaintenanceTaskController {

    @POST
    public Response schedule(MaintenanceTaskDTO task) {
        // TODO: Delegate schedule requests to MaintenanceTaskService after fleet-scope authorisation.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}/complete")
    public Response complete(@PathParam("id") Long id) {
        // TODO: Delegate completion and optionally create a corresponding historical maintenance record.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
