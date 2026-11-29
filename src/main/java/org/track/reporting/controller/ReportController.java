package org.track.reporting.controller;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.reporting.dto.ReportRequestDTO;

/** Endpoint declaration for optional report exports. */
@Path("/api/reports")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReportController {

    @POST
    @Path("/export")
    public Response export(ReportRequestDTO request) {
        // TODO: Delegate to ReportExportService and set the response media type/content-disposition for the selected format.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
