package com.example.notification.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "notifications")
public class NotificationEntity {

    @Id
    @GeneratedValue
    private UUID id;  // Primary key

    @Column(nullable = false)
    private String userId;  // Recipient identifier (user ID, email, phone, etc.)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;  // EMAIL / SMS / PUSH

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationStatus status;  // PENDING / SENT / FAILED

    private int retryCount = 0;  // Number of retry attempts

    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime sentAt;

    // Constructors
    public NotificationEntity() {}

    public NotificationEntity(String userId, NotificationType type, String message, NotificationStatus status) {
        this.userId = userId;
        this.type = type;
        this.message = message;
        this.status = status;
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public NotificationType getType() { return type; }
    public void setType(NotificationType type) { this.type = type; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public NotificationStatus getStatus() { return status; }
    public void setStatus(NotificationStatus status) { this.status = status; }

    public int getRetryCount() { return retryCount; }
    public void setRetryCount(int retryCount) { this.retryCount = retryCount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
}
