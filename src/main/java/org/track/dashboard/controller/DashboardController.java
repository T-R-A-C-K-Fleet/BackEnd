package org.track.dashboard.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**  Endpoint declarations for dashboard-read models; front-end localisation happens outside this API. */
@Path("/api/dashboard")
@Produces(MediaType.APPLICATION_JSON)
public class DashboardController {

    @GET
    @Path("/fleets/{fleetId}/overview")
    public Response getFleetOverview(@PathParam("fleetId") Integer fleetId) {
        // TODO: Enforce Fleet Manager or Admin scope before serving aggregated live state counts.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/vehicles/{vehicleId}/live-status")
    public Response getVehicleLiveStatus(@PathParam("vehicleId") Integer vehicleId) {
        // TODO: Enforce Driver assignment or fleet scope before serving the vehicle live-status read model.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
