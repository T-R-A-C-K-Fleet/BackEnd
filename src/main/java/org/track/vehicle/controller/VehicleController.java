package org.track.vehicle.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.vehicle.dto.VehicleDTO;
import org.track.vehicle.mapper.VehicleMapper;
import org.track.vehicle.service.VehicleService;

/**
 * Endpoint declarations only.
 */
@Path("/api/vehicles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VehicleController {
    @Inject
    VehicleService vehicleService;

    @Inject
    VehicleMapper vehicleMapper;

    @GET
    public Response getAll(@QueryParam("fleetId") Integer fleetId) {
        var vehicles = (fleetId != null)
                ? vehicleService.getVehiclesByFleet(fleetId)
                : vehicleService.getAllVehicles();
        var dtos = vehicles.stream()
                .map(vehicleMapper::toDto)
                .toList();
        return Response.ok(dtos).build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        var vehicle = vehicleService.getVehicleById(id);
        return vehicle.map(v -> Response.ok(vehicleMapper.toDto(v)).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(VehicleDTO vehicle) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Integer id, VehicleDTO vehicle) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Integer id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
