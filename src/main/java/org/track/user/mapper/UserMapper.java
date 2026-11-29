package org.track.user.mapper;

import org.track.common.mapper.EntityMapper;
import org.track.user.dto.UserDTO;
import org.track.user.entity.User;

/** Mapper contract. It must never expose password hashes or authentication secrets in API DTOs. */
public interface UserMapper extends EntityMapper<User, UserDTO> {
}
