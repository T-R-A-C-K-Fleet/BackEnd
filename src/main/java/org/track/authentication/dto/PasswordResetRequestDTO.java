package org.track.authentication.dto;

/** Contract for requesting a password-reset link. */
public record PasswordResetRequestDTO(String email) {
}
