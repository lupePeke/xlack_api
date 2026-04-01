package com.xlack.service;

import com.xlack.service.dto.MessageDTO;
import com.xlack.service.exception.ResourceNotFoundException;
import com.xlack.service.exception.UserNotInChannelException;

/**
 * Service interface for channel message operations.
 *
 * This service handles sending messages to channels, including
 * validation, mention processing, and notification publishing.
 */
public interface ChannelMessageService {

    /**
     * Sends a message to a channel.
     *
     * Validates user membership, processes mentions, saves the message,
     * and publishes it to the channel.
     *
     * @param content the message content
     * @param senderId the ID of the sender
     * @param channelId the ID of the target channel
     * @param parentId the ID of the parent message (for threading), can be null
     * @return the saved Message DTO
     * @throws ResourceNotFoundException if sender or parent message not found
     * @throws UserNotInChannelException if sender is not a member of the channel
     */
    MessageDTO sendMessage(String content, Long senderId, String channelId, String parentId);
}
