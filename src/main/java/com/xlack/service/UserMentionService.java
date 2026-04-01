package com.xlack.service;

import java.util.List;

/**
 * Service interface for user mention processing.
 *
 * This service extracts usernames mentioned in message content
 * using the @username pattern for notification purposes.
 */
public interface UserMentionService {

    /**
     * Extracts all user mentions from message content.
     *
     * Parses the content for patterns like @username and returns
     * a list of mentioned usernames without the @ symbol.
     *
     * @param content the message content to parse
     * @return list of mentioned usernames
     */
    List<String> extractMentions(String content);
}
