package com.talentpulse.auth.controller;

import com.talentpulse.auth.dto.AuthResponse;
import com.talentpulse.auth.dto.LoginRequest;
import com.talentpulse.auth.dto.RegisterRequest;
import com.talentpulse.auth.dto.UserDto;
import com.talentpulse.auth.exception.UserAlreadyExistsException;
import com.talentpulse.auth.exception.InvalidCredentialsException;
import com.talentpulse.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            AuthResponse response = authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (UserAlreadyExistsException ex) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", HttpStatus.CONFLICT.value());
            err.put("error", "Conflict");
            err.put("message", ex.getMessage());
            err.put("fieldErrors", Map.of("email", ex.getMessage()));
            return ResponseEntity.status(HttpStatus.CONFLICT).body(err);
        } catch (IllegalArgumentException ex) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", HttpStatus.BAD_REQUEST.value());
            err.put("error", "Bad Request");
            err.put("message", ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        } catch (Exception ex) {
            ex.printStackTrace();
            Map<String, Object> err = new HashMap<>();
            err.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
            err.put("error", "Internal Server Error");
            err.put("message", ex.getMessage() != null && !ex.getMessage().isBlank() ? ex.getMessage() : "Registration failed.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (InvalidCredentialsException ex) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", HttpStatus.UNAUTHORIZED.value());
            err.put("error", "Unauthorized");
            err.put("message", ex.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(err);
        } catch (Exception ex) {
            ex.printStackTrace();
            Map<String, Object> err = new HashMap<>();
            err.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
            err.put("error", "Internal Server Error");
            err.put("message", ex.getMessage() != null && !ex.getMessage().isBlank() ? ex.getMessage() : "Login failed.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        try {
            String email = authentication.getName();
            UserDto userDto = authService.getCurrentUser(email);
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
