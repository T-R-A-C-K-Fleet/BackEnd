package org.track.notification.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.track.notification.entity.Notification;

/** Persistence adapter scaffold for notification delivery records. */
@ApplicationScoped
public class NotificationRepository implements PanacheRepository<Notification> {
}
