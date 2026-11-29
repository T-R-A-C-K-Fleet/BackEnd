package org.track.common.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.common.service.ReferenceDataService;

/**
 * Endpoint declarations only.
 */
@Path("/api/reference-data")
@Produces(MediaType.APPLICATION_JSON)
public class ReferenceDataController {
    @Inject
    ReferenceDataService referenceDataService;

    @GET
    @Path("/components")
    public Response getComponents() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/fuel-types")
    public Response getFuelTypes() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/transmissions")
    public Response getTransmissions() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/vehicle-types")
    public Response getVehicleTypes() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
