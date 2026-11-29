package org.track.device.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.device.dto.FirmwareVersionDTO;
import org.track.device.service.FirmwareVersionService;

/**
 * Endpoint declarations only.
 */
@Path("/api/firmware-versions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FirmwareVersionController {
    @Inject
    FirmwareVersionService firmwareVersionService;

    @GET
    public Response getAll() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{version}")
    public Response getByVersion(@PathParam("version") String version) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response create(FirmwareVersionDTO version) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{version}")
    public Response update(@PathParam("version") String version, FirmwareVersionDTO dto) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{version}")
    public Response delete(@PathParam("version") String version) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
