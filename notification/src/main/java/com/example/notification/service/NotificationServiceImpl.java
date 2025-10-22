package com.example.notification.service;

import com.example.notification.model.NotificationEntity;
import com.example.notification.model.NotificationEvent;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService{
    private final EmailService emailService;
    private final SmsService smsService;


    public NotificationServiceImpl(EmailService emailService,
            SmsService smsService) {
        this.emailService = emailService;
        this.smsService = smsService;

    }

}
