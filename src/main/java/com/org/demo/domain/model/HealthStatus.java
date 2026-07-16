package com.org.demo.domain.model;

/**
 * Value object that represents the health status of the system.
 * Immutable by design (record).
 */
public record HealthStatus(String status, String message) {

    public HealthStatus {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("status must not be blank");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
    }

    public static HealthStatus healthy() {
        return new HealthStatus("UP", "Application is running correctly");
    }

    public static HealthStatus unhealthy(String reason) {
        return new HealthStatus("DOWN", reason);
    }
}
