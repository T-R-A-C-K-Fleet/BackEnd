package org.track.audit.mapper;

import org.track.audit.dto.SecurityAuditEventDTO;
import org.track.audit.entity.SecurityAuditEvent;
import org.track.common.mapper.EntityMapper;

/** Mapper contract. Audit entries must not include secrets or password material. */
public interface SecurityAuditEventMapper extends EntityMapper<SecurityAuditEvent, SecurityAuditEventDTO> {
}
