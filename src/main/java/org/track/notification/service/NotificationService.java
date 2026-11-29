package org.track.notification.service;

import jakarta.enterprise.context.ApplicationScoped;

/** Application-service seam for FR-ALT-04 notification routing. */
@ApplicationScoped
public class NotificationService {

    public void notifyAffectedUsers(Long alertId) {
        // TODO: Resolve the assigned driver and fleet managers, persist delivery attempts, and dispatch by severity.
        throw new UnsupportedOperationException("Notification delivery is a scaffold");
    }
}
