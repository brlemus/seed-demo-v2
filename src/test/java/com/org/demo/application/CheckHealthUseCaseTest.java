package com.org.demo.application;

import com.org.demo.domain.model.HealthStatus;
import com.org.demo.domain.port.HealthCheckPort;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CheckHealthUseCaseTest {

    @Test
    void execute_shouldReturnStatusFromPort() {
        // Arrange
        var expectedStatus = HealthStatus.healthy();
        HealthCheckPort port = mock(HealthCheckPort.class);
        when(port.check()).thenReturn(expectedStatus);

        var useCase = new CheckHealthUseCase(port);

        // Act
        var result = useCase.execute();

        // Assert
        assertEquals(expectedStatus, result);
        verify(port, times(1)).check();
    }

    @Test
    void execute_shouldDelegateToPortWithoutModifyingResult() {
        // Arrange
        var unhealthy = HealthStatus.unhealthy("DB down");
        HealthCheckPort port = mock(HealthCheckPort.class);
        when(port.check()).thenReturn(unhealthy);

        var useCase = new CheckHealthUseCase(port);

        // Act
        var result = useCase.execute();

        // Assert
        assertEquals("DOWN", result.status());
        assertEquals("DB down", result.message());
    }
}
