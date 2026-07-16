package com.org.demo.interfaces.rest;

import com.org.demo.application.CheckHealthUseCase;
import com.org.demo.interfaces.rest.dto.HealthResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST adapter: maps HTTP to use-case invocation and translates
 * domain objects to DTOs. No business logic here.
 */
@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    private final CheckHealthUseCase checkHealthUseCase;

    public HealthController(CheckHealthUseCase checkHealthUseCase) {
        this.checkHealthUseCase = checkHealthUseCase;
    }

    @GetMapping
    public ResponseEntity<HealthResponse> health() {
        var status = checkHealthUseCase.execute();
        var response = new HealthResponse(status.status(), status.message());
        return ResponseEntity.ok(response);
    }
}
