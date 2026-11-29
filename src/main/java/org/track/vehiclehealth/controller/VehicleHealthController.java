package org.track.vehiclehealth.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.vehiclehealth.dto.VehicleHealthSnapshotDTO;
import org.track.vehiclehealth.dto.VehicleTireSnapshotDTO;
import org.track.vehiclehealth.service.VehicleHealthService;
import org.track.vehiclehealth.service.VehicleTireSnapshotService;

/**
 * Endpoint declarations only.
 */
@Path("/api/vehicle-health")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VehicleHealthController {
    @Inject
    VehicleHealthService vehicleHealthService;
    @Inject
    VehicleTireSnapshotService vehicleTireSnapshotService;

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
    public Response create(VehicleHealthSnapshotDTO snapshot) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, VehicleHealthSnapshotDTO snapshot) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/{id}/tires")
    public Response getTires(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    @Path("/{id}/tires")
    public Response saveTire(@PathParam("id") Long id, VehicleTireSnapshotDTO tire) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
