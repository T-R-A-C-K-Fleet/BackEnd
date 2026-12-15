package org.track.telemetry.controller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.telemetry.dto.TelemetryIngestRequest;
import org.track.telemetry.service.TelemetryService;

@Path("/api/telemetry")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TelemetryResource {

    @Inject
    TelemetryService telemetryService;

    @POST
    public Response ingest(@Valid TelemetryIngestRequest request) {
        return Response.status(Response.Status.CREATED)
                .entity(telemetryService.ingest(request))
                .build();
    }
}
