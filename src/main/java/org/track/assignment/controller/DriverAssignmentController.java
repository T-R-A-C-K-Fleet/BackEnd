package org.track.assignment.controller;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.assignment.dto.DriverVehicleAssignmentDTO;

/** Endpoint declarations for fleet-manager assignment actions. */
@Path("/api/driver-assignments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DriverAssignmentController {

    @POST
    public Response assign(DriverVehicleAssignmentDTO assignment) {
        // TODO: Delegate to DriverAssignmentService after server-side role and fleet-scope checks.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}/end")
    public Response end(@PathParam("id") Long id) {
        // TODO: Delegate assignment completion while retaining the assignment history.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
