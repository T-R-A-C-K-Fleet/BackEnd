package org.track.authentication.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.track.authentication.dto.LoginRequestDTO;

/** Security boundary for FR-AUTH-01, FR-AUTH-04 through FR-AUTH-06, and NFR-SEC-05. */
@ApplicationScoped
public class AuthenticationService {

    public void login(LoginRequestDTO request) {
        // TODO: Verify the password hash, reject deactivated or locked accounts, update failed-attempt state, issue a session, and audit the result.
        throw new UnsupportedOperationException("Authentication is a scaffold");
    }

    public void requestPasswordReset(String email) {
        // TODO: Create a short-lived single-use reset token and send it without disclosing whether the account exists.
        throw new UnsupportedOperationException("Password reset is a scaffold");
    }
}
