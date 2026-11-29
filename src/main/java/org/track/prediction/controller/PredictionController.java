package org.track.prediction.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.prediction.dto.RulPredictionDTO;
import org.track.prediction.service.PredictionService;

/**
 * Endpoint declarations only.
 */
@Path("/api/rul-predictions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PredictionController {
    @Inject
    PredictionService predictionService;

    @GET
    public Response getAll(@QueryParam("vehicleId") Integer vehicleId) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    public Response create(RulPredictionDTO prediction) {
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
