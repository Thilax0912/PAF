package com.campus.service;

import com.campus.controller.WebSocketController;
import com.campus.model.Notification;
import com.campus.model.NotificationType;
import com.campus.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class RealtimeNotificationService {

    @Autowired
    @Lazy
    private NotificationService notificationService;

    @Autowired
    private WebSocketController webSocketController;

    public void createAndSendNotification(User user, NotificationType type, String message) {
        createAndSendNotification(user, type, message, null, null);
    }

    public void createAndSendNotification(User user, NotificationType type, String message, 
                                        Long referenceId, String referenceType) {
        Notification notification = notificationService.createNotification(user, type, message, referenceId, referenceType);
        
        if (notification != null) {
            webSocketController.sendNotificationToUser(user.getId(), notification);
            
            long unreadCount = notificationService.getUnreadNotificationCount(user.getId());
            webSocketController.sendUnreadCountUpdate(user.getId(), unreadCount);
        }
    }

    public void createAndSendNotification(Long userId, NotificationType type, String message) {
        createAndSendNotification(userId, type, message, null, null);
    }

    public void createAndSendNotification(Long userId, NotificationType type, String message, 
                                        Long referenceId, String referenceType) {
        notificationService.createNotificationForUser(userId, type, message, referenceId, referenceType);
        
        long unreadCount = notificationService.getUnreadNotificationCount(userId);
        webSocketController.sendUnreadCountUpdate(userId, unreadCount);
    }
}
