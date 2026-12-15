package org.track.telemetry.controller;

import io.quarkus.websockets.next.OnOpen;
import io.quarkus.websockets.next.OpenConnections;
import io.quarkus.websockets.next.WebSocket;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.TransactionPhase;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;
import org.track.telemetry.dto.TelemetryLiveFrame;

import java.util.Objects;

@WebSocket(path = "/ws/fleets/{fleetId}/telemetry")
public class TelemetryStreamSocket {

    private static final Logger LOG = Logger.getLogger(TelemetryStreamSocket.class);

    @Inject
    OpenConnections openConnections;

    @OnOpen
    void onOpen() {
    }

    void broadcast(@Observes(during = TransactionPhase.AFTER_SUCCESS) TelemetryLiveFrame frame) {
        String fleetId = frame.fleetId().toString();
        openConnections.stream()
                .filter(connection -> Objects.equals(connection.pathParam("fleetId"), fleetId))
                .forEach(connection -> connection.sendText(frame)
                        .subscribe().with(
                                ignored -> {
                                },
                                failure -> LOG.error("Failed to broadcast telemetry frame", failure)));
    }
}
