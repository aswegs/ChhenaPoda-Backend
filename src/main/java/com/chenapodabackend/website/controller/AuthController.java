package com.chenapodabackend.website.controller;

import com.chenapodabackend.website.dto.AuthRequest;
import com.chenapodabackend.website.dto.AuthResponse;
import com.chenapodabackend.website.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service = service; }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody AuthRequest req) {
        return service.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest req) {
        return service.login(req);
    }
}
