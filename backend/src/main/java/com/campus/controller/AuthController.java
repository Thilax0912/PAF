package com.campus.controller;

import com.campus.dto.AuthResponse;
import com.campus.dto.UserDTO;
import com.campus.model.User;
import com.campus.service.JwtTokenService;
import com.campus.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        UserDTO userDTO = new UserDTO(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole(),
            user.getAvatarUrl(),
            user.getBookingNotifications(),
            user.getTicketNotifications(),
            user.getCommentNotifications()
        );
        
        return ResponseEntity.ok(userDTO);
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("Invalid token format");
        }

        String token = authHeader.substring(7);
        if (jwtTokenService.validateToken(token)) {
            String email = jwtTokenService.extractUsername(token);
            Long userId = jwtTokenService.extractUserId(token);
            String role = jwtTokenService.extractRole(token);
            
            Map<String, Object> response = new HashMap<>();
            response.put("valid", true);
            response.put("email", email);
            response.put("userId", userId);
            response.put("role", role);
            
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.ok(Map.of("valid", false));
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String newToken = jwtTokenService.generateToken(user);
        
        AuthResponse response = new AuthResponse(
            newToken,
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole(),
            user.getAvatarUrl()
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/login")
    public ResponseEntity<?> loginPage() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Please use OAuth2 login");
        response.put("googleLogin", "/api/oauth2/authorization/google");
        return ResponseEntity.ok(response);
    }
}
