package com.org.demo.domain.port;

import com.org.demo.domain.model.HealthStatus;

/**
 * Port (output): contract that infrastructure must satisfy
 * to check the system health. The domain only knows this interface.
 */
public interface HealthCheckPort {

    HealthStatus check();
}
