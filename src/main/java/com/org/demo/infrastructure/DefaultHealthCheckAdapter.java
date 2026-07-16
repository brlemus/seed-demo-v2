package com.org.demo.infrastructure;

import com.org.demo.domain.model.HealthStatus;
import com.org.demo.domain.port.HealthCheckPort;
import org.springframework.stereotype.Component;

/**
 * Adapter (infrastructure): implements the port.
 * This is the only place allowed to have Spring annotations
 * for this concern.
 */
@Component
public class DefaultHealthCheckAdapter implements HealthCheckPort {

    @Override
    public HealthStatus check() {
        return HealthStatus.healthy();
    }
}
