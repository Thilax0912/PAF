package com.campus.service;

import com.campus.dto.UserDTO;
import com.campus.dto.NotificationPreferencesDTO;
import com.campus.model.Role;
import com.campus.model.User;
import com.campus.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public List<User> findAllActiveUsers() {
        return userRepository.findAll().stream()
                .filter(User::getEnabled)
                .collect(Collectors.toList());
    }

    public List<User> findUsersByRole(Role role) {
        return userRepository.findActiveUsersByRole(role);
    }

    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    public UserDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        return convertToDTO(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Page<UserDTO> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    public UserDTO updateUserNotificationPreferences(Long userId, NotificationPreferencesDTO preferences) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        user.setBookingNotifications(preferences.getBookingNotifications());
        user.setTicketNotifications(preferences.getTicketNotifications());
        user.setCommentNotifications(preferences.getCommentNotifications());
        
        user = userRepository.save(user);
        return convertToDTO(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public UserDTO updateUserRole(Long userId, Role role) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        user.setRole(role);
        user = userRepository.save(user);
        return convertToDTO(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void disableUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        user.setEnabled(false);
        userRepository.save(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void enableUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        user.setEnabled(true);
        userRepository.save(user);
    }

    private UserDTO convertToDTO(User user) {
        return new UserDTO(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole(),
            user.getAvatarUrl(),
            user.getBookingNotifications(),
            user.getTicketNotifications(),
            user.getCommentNotifications()
        );
    }
}
