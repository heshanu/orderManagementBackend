package com.example.notification.kafka;

import com.example.notification.model.NotificationEvent;
import com.example.notification.service.EmailService;
import com.example.notification.service.NotificationService;
import com.example.notification.service.SmsService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {
    private final NotificationService notificationService;

    public NotificationListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "notifications", groupId = "notification-group")
    public void consume(NotificationEvent event) {
        System.out.println("📩 Received event: " + event);
        notificationService.sendNotification(event);
    }
}
