package org.track.auth.dto;

/** Write-only login request. Password values must never be logged or echoed in responses. */
public record LoginRequestDTO(String email, String password) {
}
