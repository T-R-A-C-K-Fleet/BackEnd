package org.track.alert.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.alert.dto.AlertDTO;
import org.track.alert.service.AlertService;

/**
 * Endpoint declarations only.
 */
@Path("/api/alerts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlertController {
    @Inject
    AlertService alertService;

    @GET
    public Response getAll(@QueryParam("vehicleId") Integer vehicleId, @QueryParam("status") String status) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response create(AlertDTO alert) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, AlertDTO alert) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
