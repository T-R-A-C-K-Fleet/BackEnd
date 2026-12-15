package org.track.fleet.service;

import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;

@ApplicationScoped
public class FleetPolicy {

    public String classifySpeedState(BigDecimal speedKph) {
        return speedKph.signum() == 0 ? "STOPPED" : "MOVING";
    }
}
