package org.track.maintenance.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.maintenance.dto.ServiceTypeDTO;
import org.track.maintenance.service.ServiceTypeService;

/**
 * Endpoint declarations only.
 */
@Path("/api/service-types")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ServiceTypeController {
    @Inject
    ServiceTypeService serviceTypeService;

    @GET
    public Response getAll() {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response create(ServiceTypeDTO serviceType) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{serviceType}")
    public Response delete(@PathParam("serviceType") String serviceType) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
