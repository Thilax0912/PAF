package com.campus.security;

import com.campus.dto.AuthResponse;
import com.campus.model.Role;
import com.campus.model.User;
import com.campus.repository.UserRepository;
import com.campus.service.JwtTokenService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Value("${frontend.url}")
    private String frontendUrl;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        String picture = oAuth2User.getAttribute("picture");
        String providerId = oAuth2User.getAttribute("sub");

        Optional<User> userOptional = userRepository.findByEmail(email);
        User user;

        if (userOptional.isPresent()) {
            user = userOptional.get();
            user.setAvatarUrl(picture);
            user.setUpdatedAt(LocalDateTime.now());
            userRepository.save(user);
        } else {
            user = new User();
            user.setEmail(email);
            user.setFullName(name);
            user.setRole(Role.USER);
            user.setProvider("GOOGLE");
            user.setProviderId(providerId);
            user.setAvatarUrl(picture);
            user.setEnabled(true);
            user.setBookingNotifications(true);
            user.setTicketNotifications(true);
            user.setCommentNotifications(true);
            user.setCreatedAt(LocalDateTime.now());
            user = userRepository.save(user);
        }

        String jwtToken = jwtTokenService.generateToken(user);
        
        AuthResponse authResponse = new AuthResponse(
            jwtToken,
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole(),
            user.getAvatarUrl()
        );

        String redirectUrl = String.format("%s/auth/callback?token=%s&id=%d&name=%s&email=%s&role=%s",
            frontendUrl,
            jwtToken,
            user.getId(),
            java.net.URLEncoder.encode(user.getFullName(), "UTF-8"),
            java.net.URLEncoder.encode(user.getEmail(), "UTF-8"),
            user.getRole().name()
        );

        getRedirectStrategy().sendRedirect(request, response, redirectUrl);
    }
}
