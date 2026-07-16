package com.org.demo.infrastructure.config;

import com.org.demo.application.CheckHealthUseCase;
import com.org.demo.domain.port.HealthCheckPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Wires use cases with their ports.
 * Spring configuration lives exclusively in infrastructure.
 */
@Configuration
public class ApplicationConfig {

    @Bean
    public CheckHealthUseCase checkHealthUseCase(HealthCheckPort healthCheckPort) {
        return new CheckHealthUseCase(healthCheckPort);
    }
}
