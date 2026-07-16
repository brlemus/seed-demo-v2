package com.org.demo.interfaces.rest;

import com.org.demo.application.CheckHealthUseCase;
import com.org.demo.domain.model.HealthStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HealthController.class)
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CheckHealthUseCase checkHealthUseCase;

    @Test
    void getHealth_shouldReturn200WithUpStatus() throws Exception {
        // Arrange
        when(checkHealthUseCase.execute()).thenReturn(HealthStatus.healthy());

        // Act & Assert
        mockMvc.perform(get("/api/v1/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void getHealth_shouldReturn200WithDownStatus() throws Exception {
        // Arrange
        when(checkHealthUseCase.execute()).thenReturn(HealthStatus.unhealthy("DB down"));

        // Act & Assert
        mockMvc.perform(get("/api/v1/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DOWN"))
                .andExpect(jsonPath("$.message").value("DB down"));
    }
}
