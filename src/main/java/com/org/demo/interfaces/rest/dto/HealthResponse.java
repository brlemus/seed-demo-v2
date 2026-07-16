package com.org.demo.interfaces.rest.dto;

/**
 * DTO used exclusively in the interfaces layer.
 * It is never seen by domain or application layers.
 */
public record HealthResponse(String status, String message) {}
