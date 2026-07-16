package com.org.demo.application;

import com.org.demo.domain.model.HealthStatus;
import com.org.demo.domain.port.HealthCheckPort;

/**
 * Use case: orchestrates domain logic and delegates to the port.
 * No Spring, JPA or HTTP knowledge here.
 */
public class CheckHealthUseCase {

    private final HealthCheckPort healthCheckPort;

    public CheckHealthUseCase(HealthCheckPort healthCheckPort) {
        this.healthCheckPort = healthCheckPort;
    }

    public HealthStatus execute() {
        return healthCheckPort.check();
    }
}
