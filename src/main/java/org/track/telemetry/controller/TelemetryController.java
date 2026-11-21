package org.track.telemetry.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.telemetry.dto.TelemetryReadingDTO;
import org.track.telemetry.dto.TelemetryRequestDTO;
import org.track.telemetry.service.TelemetryService;

import java.time.Instant;
import java.util.List;

@Path("/api/telemetry")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TelemetryController {

    @Inject
    TelemetryService telemetryService;

    @POST
    @Path("/readings")
    public Response ingestTelemetryReadings(TelemetryRequestDTO request) {
        // TODO: Implement telemetry ingestion logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/readings/vehicle/{vehicleId}")
    public Response getTelemetryByVehicle(
            @PathParam("vehicleId") Integer vehicleId,
            @QueryParam("start") String start,
            @QueryParam("end") String end,
            @QueryParam("pid") List<String> pids) {
        // TODO: Implement get telemetry by vehicle logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/readings/latest/vehicle/{vehicleId}")
    public Response getLatestTelemetryByVehicle(
            @PathParam("vehicleId") Integer vehicleId,
            @QueryParam("pid") List<String> pids) {
        // TODO: Implement get latest telemetry logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @GET
    @Path("/readings/aggregated/vehicle/{vehicleId}")
    public Response getAggregatedTelemetry(
            @PathParam("vehicleId") Integer vehicleId,
            @QueryParam("start") String start,
            @QueryParam("end") String end,
            @QueryParam("pid") List<String> pids,
            @QueryParam("aggregation") String aggregation) {
        // TODO: Implement aggregated telemetry logic
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
