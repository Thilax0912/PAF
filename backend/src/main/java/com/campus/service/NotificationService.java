package com.campus.service;

import com.campus.dto.NotificationDTO;
import com.campus.model.Notification;
import com.campus.model.NotificationType;
import com.campus.model.User;
import com.campus.repository.NotificationRepository;
import com.campus.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    @Lazy
    private RealtimeNotificationService realtimeNotificationService;

    public Notification createNotification(User user, NotificationType type, String message) {
        return createNotification(user, type, message, null, null);
    }

    public Notification createNotification(User user, NotificationType type, String message, 
                                        Long referenceId, String referenceType) {
        if (!shouldSendNotification(user, type)) {
            return null;
        }

        Notification notification = new Notification(user, type, message, referenceId, referenceType);
        return notificationRepository.save(notification);
    }

    public void createNotificationForUser(Long userId, NotificationType type, String message) {
        createNotificationForUser(userId, type, message, null, null);
    }

    public void createNotificationForUser(Long userId, NotificationType type, String message, 
                                        Long referenceId, String referenceType) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        createNotification(user, type, message, referenceId, referenceType);
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public Page<NotificationDTO> getUserNotifications(Long userId, Pageable pageable) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable)
                .map(this::convertToDTO);
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public List<NotificationDTO> getUnreadNotifications(Long userId) {
        return notificationRepository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public Long getUnreadNotificationCount(Long userId) {
        return notificationRepository.countUnreadNotifications(userId);
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public boolean markNotificationAsRead(Long userId, Long notificationId) {
        int updated = notificationRepository.markAsRead(notificationId, userId);
        return updated > 0;
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public int markAllNotificationsAsRead(Long userId) {
        return notificationRepository.markAllAsRead(userId);
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public List<NotificationDTO> getNotificationsByType(Long userId, NotificationType type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        return notificationRepository.findByUserIdAndType(userId, type)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public List<NotificationDTO> getNotificationsByReference(Long userId, Long referenceId, String referenceType) {
        return notificationRepository.findByReference(userId, referenceId, referenceType)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void deleteNotification(Long notificationId) {
        notificationRepository.deleteById(notificationId);
    }

    public void deleteNotificationsByReference(Long referenceId, String referenceType) {
        List<Notification> notifications = notificationRepository.findAll().stream()
                .filter(n -> referenceId.equals(n.getReferenceId()) && referenceType.equals(n.getReferenceType()))
                .collect(Collectors.toList());
        
        notificationRepository.deleteAll(notifications);
    }

    private boolean shouldSendNotification(User user, NotificationType type) {
        return switch (type) {
            case BOOKING -> user.getBookingNotifications();
            case TICKET -> user.getTicketNotifications();
            case COMMENT -> user.getCommentNotifications();
            case SYSTEM -> true; // System notifications are always sent
        };
    }

    private NotificationDTO convertToDTO(Notification notification) {
        return new NotificationDTO(
            notification.getId(),
            notification.getType(),
            notification.getMessage(),
            notification.getIsRead(),
            notification.getReferenceId(),
            notification.getReferenceType(),
            notification.getCreatedAt()
        );
    }
}
