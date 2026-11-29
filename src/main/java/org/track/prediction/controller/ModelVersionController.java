package org.track.prediction.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.prediction.dto.ModelVersionDTO;
import org.track.prediction.service.ModelVersionService;

/**
 * Endpoint declarations only.
 */
@Path("/api/model-versions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModelVersionController {
    @Inject
    ModelVersionService modelVersionService;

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
    public Response create(ModelVersionDTO version) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{version}")
    public Response update(@PathParam("version") String version, ModelVersionDTO dto) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{version}")
    public Response delete(@PathParam("version") String version) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
