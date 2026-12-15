package org.track.telemetry;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.track.telemetry.repository.TelemetryRepository;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertTrue;

@QuarkusTest
class TelemetryResourceTest {

    @Inject
    TelemetryRepository telemetryRepository;

    @Test
    void ingestsTelemetryAndPersistsTheReading() {
        Instant capturedAt = Instant.now().truncatedTo(ChronoUnit.MICROS);

        given()
                .contentType("application/json")
                .body("""
                        {
                          "vin": "VIN00000000000001",
                          "capturedAt": "%s",
                          "speedKph": 42.5,
                          "latitude": 30.0444,
                          "longitude": 31.2357
                        }
                        """.formatted(capturedAt))
                .when()
                .post("/api/telemetry")
                .then()
                .statusCode(201)
                .body("fleetId", equalTo(1))
                .body("vehicleId", equalTo(1))
                .body("vin", equalTo("VIN00000000000001"))
                .body("registrationNumber", equalTo("ABC-101"))
                .body("speedState", equalTo("MOVING"))
                .body("latitude", notNullValue())
                .body("longitude", notNullValue());

        assertTrue(telemetryRepository.findLatestByVehicleId(1)
                .map(telemetry -> telemetry.getTs().equals(capturedAt))
                .orElse(false));
    }

    @Test
    void returnsNotFoundForUnknownVin() {
        given()
                .contentType("application/json")
                .body("""
                        {
                          "vin": "UNKNOWNVIN0000000",
                          "capturedAt": "2026-01-01T00:00:00Z",
                          "speedKph": 0,
                          "latitude": 0,
                          "longitude": 0
                        }
                        """)
                .when()
                .post("/api/telemetry")
                .then()
                .statusCode(404);
    }
}
