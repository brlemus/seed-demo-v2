package com.org.demo.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HealthStatusTest {

    // --- factory: healthy ---

    @Test
    void healthy_shouldReturnUpStatus() {
        // Arrange — nothing to set up

        // Act
        var result = HealthStatus.healthy();

        // Assert
        assertEquals("UP", result.status());
        assertNotNull(result.message());
        assertFalse(result.message().isBlank());
    }

    // --- factory: unhealthy ---

    @Test
    void unhealthy_shouldReturnDownStatusWithReason() {
        // Arrange
        String reason = "Database unreachable";

        // Act
        var result = HealthStatus.unhealthy(reason);

        // Assert
        assertEquals("DOWN", result.status());
        assertEquals(reason, result.message());
    }

    // --- constructor invariants ---

    @Test
    void constructor_shouldThrow_whenStatusIsBlank() {
        // Arrange — blank status

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> new HealthStatus("", "some message")
        );
    }

    @Test
    void constructor_shouldThrow_whenMessageIsNull() {
        // Arrange — null message

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> new HealthStatus("UP", null)
        );
    }
}
