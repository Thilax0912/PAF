package com.campus.controller;

import com.campus.dto.NotificationDTO;
import com.campus.model.Notification;
import com.campus.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/notification/send")
    @SendTo("/topic/notifications")
    public NotificationDTO sendNotification(NotificationDTO notification) {
        return notification;
    }

    public void sendNotificationToUser(Long userId, Notification notification) {
        NotificationDTO notificationDTO = new NotificationDTO(
            notification.getId(),
            notification.getType(),
            notification.getMessage(),
            notification.getIsRead(),
            notification.getReferenceId(),
            notification.getReferenceType(),
            notification.getCreatedAt()
        );

        messagingTemplate.convertAndSendToUser(
            userId.toString(),
            "/queue/notifications",
            notificationDTO
        );
    }

    public void sendUnreadCountUpdate(Long userId, Long count) {
        messagingTemplate.convertAndSendToUser(
            userId.toString(),
            "/queue/unread-count",
            count
        );
    }
}
