package com.xlack.service;

/**
 * Service interface for message reaction operations.
 *
 * This service handles adding emoji reactions to messages,
 * ensuring no duplicate reactions from the same user.
 */
public interface ReactionService {

    /**
     * Adds a reaction to a message.
     *
     * Checks if the reaction already exists; if not, saves it
     * and notifies subscribers of the reaction.
     *
     * @param messageId the ID of the message to react to
     * @param userId the ID of the user adding the reaction
     * @param type the type of reaction (e.g., "thumbs_up", "heart")
     */
    void addReaction(String messageId, String userId, String type);
}
