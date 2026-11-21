package org.track.telemetry.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.telemetry.dto.PidDefinitionDTO;
import org.track.telemetry.service.PidDefinitionService;

@Path("/api/pid-definitions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PidDefinitionController {

    @Inject
    PidDefinitionService pidDefinitionService;

    @GET
    public Response getAllPidDefinitions() {
        // TODO: Implement get all PID definitions logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{pid}")
    public Response getPidDefinitionById(@PathParam("pid") String pid) {
        // TODO: Implement get PID definition by ID logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response createPidDefinition(PidDefinitionDTO pidDefinitionDTO) {
        // TODO: Implement create PID definition logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{pid}")
    public Response updatePidDefinition(
            @PathParam("pid") String pid,
            PidDefinitionDTO pidDefinitionDTO) {
        // TODO: Implement update PID definition logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{pid}")
    public Response deletePidDefinition(@PathParam("pid") String pid) {
        // TODO: Implement delete PID definition logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
