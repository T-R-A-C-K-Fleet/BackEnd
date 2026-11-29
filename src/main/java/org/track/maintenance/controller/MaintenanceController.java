package org.track.maintenance.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.maintenance.dto.MaintenanceItemDTO;
import org.track.maintenance.dto.MaintenanceRecordDTO;
import org.track.maintenance.service.MaintenanceItemService;
import org.track.maintenance.service.MaintenanceService;

/**
 * Endpoint declarations only.
 */
@Path("/api/maintenance-records")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MaintenanceController {
    @Inject
    MaintenanceService maintenanceService;
    @Inject
    MaintenanceItemService maintenanceItemService;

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
    public Response create(MaintenanceRecordDTO record) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, MaintenanceRecordDTO record) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{id}/items")
    public Response getItems(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    @Path("/{id}/items")
    public Response createItem(@PathParam("id") Long id, MaintenanceItemDTO item) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
