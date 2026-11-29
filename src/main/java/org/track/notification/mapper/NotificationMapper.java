package org.track.notification.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.notification.dto.NotificationDTO;
import org.track.notification.entity.Notification;

/** Mapper contract. Alert and recipient references require secure relationship lookup. */
public interface NotificationMapper extends EntityMapper<Notification, NotificationDTO> {
}
