package org.track.user.dto;

/**
 * Structural API contract; passwordHash is present only because it exists in the supplied schema.
 */
public record UserDTO(Integer id, Short roleId, Integer fleetId, String fullName,
                      String email, String passwordHash, Boolean active) {
}
