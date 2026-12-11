package org.track.authentication.controller;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.track.authentication.dto.LoginRequestDTO;
import org.track.authentication.dto.PasswordResetRequestDTO;

/** Endpoint declarations for authentication and password-reset flows. */
@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthenticationController {

    @POST
    @Path("/login")
    public Response login(LoginRequestDTO request) {
        // TODO: Delegate to AuthenticationService and return a secure session response.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

    @POST
    @Path("/password-reset")
    public Response requestPasswordReset(PasswordResetRequestDTO request) {
        // TODO: Delegate reset-link delivery while returning a non-enumerating response.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
