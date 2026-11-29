package org.track.notification.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/** Endpoint declaration for a user's in-app notification inbox. */
@Path("/api/notifications")
@Produces(MediaType.APPLICATION_JSON)
public class NotificationController {

    @GET
    public Response getCurrentUsersNotifications() {
        // TODO: Read the authenticated principal and return only that user's notifications.
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }
}
