package org.track.dtc.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.dtc.dto.DtcCodeDTO;
import org.track.dtc.service.DtcCodeService;

/**
 * Endpoint declarations only.
 */
@Path("/api/dtc-codes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DtcCodeController {
    @Inject
    DtcCodeService dtcCodeService;

    @GET
    public Response getAll() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{code}")
    public Response getByCode(@PathParam("code") String code) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response create(DtcCodeDTO code) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{code}")
    public Response update(@PathParam("code") String code, DtcCodeDTO dto) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{code}")
    public Response delete(@PathParam("code") String code) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
