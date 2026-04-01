package com.xlack.service.dto;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * Data Transfer Object for Notification information.
 *
 * Used to expose notification data in API responses without
 * revealing internal entity details.
 */
@Data
public class NotificationDTO {
    /** Unique identifier for the notification */
    private Long id;
    /** ID of the user who should receive this notification */
    private String userId;
    /** The notification message content */
    private String message;
    /** Whether the notification has been read */
    private boolean read;
    /** Timestamp when the notification was created */
    private LocalDateTime createdAt;
}