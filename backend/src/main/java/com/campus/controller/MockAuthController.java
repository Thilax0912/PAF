package com.campus.controller;

import com.campus.dto.AuthResponse;
import com.campus.model.Role;
import com.campus.model.User;
import com.campus.repository.UserRepository;
import com.campus.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/mock")
public class MockAuthController {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> mockLogin(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.getOrDefault("email", "testuser@campus.edu");
        String name = loginRequest.getOrDefault("name", "Test User");
        String role = loginRequest.getOrDefault("role", "USER");

        // Find or create user
        Optional<User> existingUser = userRepository.findByEmail(email);
        User user;
        
        if (existingUser.isPresent()) {
            user = existingUser.get();
        } else {
            user = new User();
            user.setEmail(email);
            user.setFullName(name);
            user.setRole(Role.valueOf(role.toUpperCase()));
            user.setProvider("MOCK");
            user.setProviderId(email);
            user.setEnabled(true);
            user.setCreatedAt(LocalDateTime.now());
            user.setUpdatedAt(LocalDateTime.now());
            user = userRepository.save(user);
        }

        // Generate JWT token
        String token = jwtService.generateToken(user);

        // Create auth response
        AuthResponse response = new AuthResponse(
            token,
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole(),
            user.getAvatarUrl()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/users")
    public ResponseEntity<Map<String, Object>> getMockUsers() {
        Map<String, Object> users = new HashMap<>();
        
        users.put("admin", Map.of(
            "email", "admin@campus.edu",
            "name", "Admin User",
            "role", "ADMIN"
        ));
        
        users.put("user", Map.of(
            "email", "user@campus.edu", 
            "name", "Regular User",
            "role", "USER"
        ));
        
        users.put("technician", Map.of(
            "email", "tech@campus.edu",
            "name", "Technician User", 
            "role", "TECHNICIAN"
        ));

        return ResponseEntity.ok(users);
    }
}
