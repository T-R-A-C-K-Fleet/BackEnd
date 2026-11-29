package org.track.auth.dto;

/** Contract for requesting a password-reset link. */
public record PasswordResetRequestDTO(String email) {
}
