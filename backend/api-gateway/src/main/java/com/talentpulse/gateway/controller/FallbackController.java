package com.talentpulse.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/auth")
    public ResponseEntity<Map<String, Object>> authFallback() {
        return buildFallbackResponse("Authentication Service is temporarily unavailable. Please try again shortly.");
    }

    @GetMapping("/jobs")
    public ResponseEntity<Map<String, Object>> jobsFallback() {
        return buildFallbackResponse("Job Service is temporarily unavailable. Please try again shortly.");
    }

    @GetMapping("/applications")
    public ResponseEntity<Map<String, Object>> applicationsFallback() {
        return buildFallbackResponse("Application Service is temporarily unavailable. Please try again shortly.");
    }

    @GetMapping("/default")
    public ResponseEntity<Map<String, Object>> defaultFallback() {
        return buildFallbackResponse("The requested microservice is currently experiencing difficulties. Please try again later.");
    }

    private ResponseEntity<Map<String, Object>> buildFallbackResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now().toString());
        response.put("status", HttpStatus.SERVICE_UNAVAILABLE.value());
        response.put("error", "Service Unavailable");
        response.put("message", message);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}
