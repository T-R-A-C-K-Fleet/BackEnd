package org.track.tracking.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.tracking.dto.GpsPositionDTO;
import org.track.tracking.dto.TripDTO;
import org.track.tracking.service.TrackingService;

/**
 * Endpoint declarations only.
 */
@Path("/api/tracking")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TrackingController {
    @Inject
    TrackingService trackingService;

    @GET
    @Path("/positions/vehicle/{vehicleId}")
    public Response getPositions(@PathParam("vehicleId") Integer vehicleId,
                                 @QueryParam("start") String start, @QueryParam("end") String end) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    @Path("/positions")
    public Response savePosition(GpsPositionDTO position) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/trips")
    public Response getTrips(@QueryParam("vehicleId") Integer vehicleId) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/trips/{id}")
    public Response getTrip(@PathParam("id") Long id) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    @Path("/trips")
    public Response createTrip(TripDTO trip) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @PUT
    @Path("/trips/{id}")
    public Response updateTrip(@PathParam("id") Long id, TripDTO trip) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
