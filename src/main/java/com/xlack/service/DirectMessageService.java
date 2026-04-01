package com.xlack.service;

import com.xlack.service.dto.MessageDTO;

/**
 * Service interface for direct message operations.
 *
 * This service handles sending private messages between users,
 * including validation and channel ID generation.
 */
public interface DirectMessageService {

    /**
     * Sends a direct message to another user.
     *
     * Validates both sender and receiver exist, generates a unique
     * direct channel ID, saves the message, and publishes it.
     *
     * @param senderId the ID of the sender
     * @param receiverId the username of the receiver
     * @param content the message content
     * @return the saved Message entity
     * @throws ResourceNotFoundException if sender or receiver not found
     */
    MessageDTO sendDirectMessage(Long senderId, String receiverId, String content);
}
