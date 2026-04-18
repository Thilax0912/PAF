package com.campus.controller;

import com.campus.dto.NotificationDTO;
import com.campus.model.NotificationType;
import com.campus.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/notifications")
public class AdminNotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createNotification(
            @RequestParam Long userId,
            @RequestParam NotificationType type,
            @RequestParam String message,
            @RequestParam(required = false) Long referenceId,
            @RequestParam(required = false) String referenceType) {
        
        notificationService.createNotificationForUser(userId, type, message, referenceId, referenceType);
        return ResponseEntity.ok("Notification created successfully");
    }

    @DeleteMapping("/reference/{referenceType}/{referenceId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteNotificationsByReference(
            @PathVariable String referenceType,
            @PathVariable Long referenceId) {
        
        notificationService.deleteNotificationsByReference(referenceId, referenceType);
        return ResponseEntity.ok("Notifications deleted successfully");
    }
}
