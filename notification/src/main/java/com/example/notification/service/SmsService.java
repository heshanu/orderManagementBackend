package com.example.notification.service;

import org.springframework.stereotype.Service;

@Service
public class SmsService {
    public void send(String phone, String message) {
        // In real case: integrate with Twilio / AWS SNS
        System.out.println("📱 SMS sent to " + phone + ": " + message);
    }
}