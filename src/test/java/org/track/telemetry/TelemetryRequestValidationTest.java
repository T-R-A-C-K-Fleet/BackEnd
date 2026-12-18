package org.track.telemetry;

import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.track.telemetry.dto.TelemetryIngestRequest;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TelemetryRequestValidationTest {
    private static final ValidatorFactory FACTORY = Validation.byDefaultProvider()
            .configure().messageInterpolator(new ParameterMessageInterpolator())
            .buildValidatorFactory();
    private static final Instant TIME = Instant.parse("2026-01-01T00:00:00Z");

    @AfterAll
    static void closeFactory() {
        FACTORY.close();
    }

    private boolean valid(TelemetryIngestRequest request) {
        return FACTORY.getValidator().validate(request).isEmpty();
    }

    @Test
    void acceptsValidReadingAtCoordinateBoundaries() {
        assertTrue(valid(new TelemetryIngestRequest("VIN00000000000001", TIME,
                BigDecimal.ZERO, new BigDecimal("90"), new BigDecimal("-180"))));
    }

    @Test
    void rejectsMissingFieldsAndInvalidVin() {
        assertFalse(valid(new TelemetryIngestRequest("short", TIME,
                BigDecimal.ONE, BigDecimal.ZERO, BigDecimal.ZERO)));
        assertFalse(valid(new TelemetryIngestRequest("VIN00000000000001", null,
                null, null, null)));
    }

    @Test
    void rejectsNegativeSpeedAndOutOfRangeCoordinates() {
        assertFalse(valid(new TelemetryIngestRequest("VIN00000000000001", TIME,
                new BigDecimal("-1"), BigDecimal.ZERO, BigDecimal.ZERO)));
        assertFalse(valid(new TelemetryIngestRequest("VIN00000000000001", TIME,
                BigDecimal.ONE, new BigDecimal("90.01"), BigDecimal.ZERO)));
        assertFalse(valid(new TelemetryIngestRequest("VIN00000000000001", TIME,
                BigDecimal.ONE, BigDecimal.ZERO, new BigDecimal("-180.01"))));
    }
}
