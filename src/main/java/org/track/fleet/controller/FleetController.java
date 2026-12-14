package org.track.fleet.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.fleet.dto.FleetDTO;
import org.track.fleet.service.FleetService;

/**
 * Endpoint declarations only.
 */
@Path("/api/fleets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FleetController {
    @Inject
    FleetService fleetService;

    @GET
    public Response getAll() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{fleetId}/overview")
    public Response getTelemetryOverview(@PathParam("fleetId") Integer fleetId) {
        return Response.ok(fleetService.getTelemetryOverview(fleetId)).build();
    }

    @POST
    public Response create(FleetDTO fleet) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Integer id, FleetDTO fleet) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Integer id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
