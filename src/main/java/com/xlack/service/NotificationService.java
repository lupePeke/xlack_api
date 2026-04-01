package com.xlack.service;

import java.util.List;

import com.xlack.service.dto.NotificationDTO;

/**
 * Service interface for notification management operations.
 *
 * This service provides access to user notifications,
 * returning DTOs to avoid exposing internal entities.
 */
public interface NotificationService {

    /**
     * Retrieves all notifications for a specific user.
     *
     * @param userId the ID of the user whose notifications to retrieve
     * @return list of notifications for the user as DTOs
     */
    List<NotificationDTO> getNotificationsByUserId(String userId);
}