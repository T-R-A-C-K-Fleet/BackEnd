package org.track.dtc.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.dtc.dto.DtcEventDTO;
import org.track.dtc.dto.DtcFreezeFrameValueDTO;
import org.track.dtc.service.DtcFreezeFrameService;
import org.track.dtc.service.DtcService;

/**
 * Endpoint declarations only.
 */
@Path("/api/dtc-events")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DtcController {
    @Inject
    DtcService dtcService;
    @Inject
    DtcFreezeFrameService dtcFreezeFrameService;

    @GET
    public Response getAll(@QueryParam("vehicleId") Integer vehicleId) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response create(DtcEventDTO event) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, DtcEventDTO event) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{id}/freeze-frame")
    public Response getFreezeFrame(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    @Path("/{id}/freeze-frame")
    public Response addFreezeFrameValue(@PathParam("id") Long id, DtcFreezeFrameValueDTO value) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
