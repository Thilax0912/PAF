package com.campus.service;

import com.campus.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.campus.security.JwtService;

@Service
public class JwtTokenService {

    @Autowired
    private JwtService jwtService;

    public String generateToken(User user) {
        return jwtService.generateToken(user);
    }

    public Boolean validateToken(String token) {
        return jwtService.validateToken(token);
    }

    public String extractUsername(String token) {
        return jwtService.extractUsername(token);
    }

    public Long extractUserId(String token) {
        return jwtService.extractUserId(token);
    }

    public String extractRole(String token) {
        return jwtService.extractRole(token);
    }
}
