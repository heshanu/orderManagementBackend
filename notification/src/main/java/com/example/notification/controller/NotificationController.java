package com.example.notification.controller;

import com.example.notification.model.NotificationEntity;
import com.example.notification.model.NotificationEvent;
import com.example.notification.service.NotificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public String sendNotification(@RequestBody NotificationEntity event) {
        notificationService.sendNotification(event);
        return "✅ Notification sent";
    }
}