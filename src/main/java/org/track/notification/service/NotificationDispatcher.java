package org.track.notification.service;

import org.track.alert.entity.Alert;

/** Port for in-app and push delivery. Implementations will use WebSockets and a push provider. */
public interface NotificationDispatcher {

    void dispatch(Alert alert);
}
