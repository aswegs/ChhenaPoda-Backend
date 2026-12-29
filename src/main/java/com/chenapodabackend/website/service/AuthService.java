package com.chenapodabackend.website.service;

import com.chenapodabackend.website.dto.AuthRequest;
import com.chenapodabackend.website.dto.AuthResponse;
import com.chenapodabackend.website.entity.User;
import com.chenapodabackend.website.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;

    public AuthService(UserRepository users, PasswordEncoder encoder, AuthenticationManager manager) {
        this.users = users;
        this.encoder = encoder;
        this.manager = manager;
    }

    public AuthResponse register(AuthRequest req) {
        String email = req.email().toLowerCase();
        if (users.findByEmail(email).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        users.save(new User(email, encoder.encode(req.password())));
        return new AuthResponse(email, "Account created");
    }

    public AuthResponse login(AuthRequest req) {
        String email = req.email().toLowerCase();
        manager.authenticate(new UsernamePasswordAuthenticationToken(email, req.password()));
        return new AuthResponse(email, "Login successful");
    }
}
