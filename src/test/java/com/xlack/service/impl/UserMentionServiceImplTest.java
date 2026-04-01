package com.xlack.service.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class UserMentionServiceImplTest {

    private final UserMentionServiceImpl service = new UserMentionServiceImpl();

    @Test
    void extractMentions_noMentions() {
        // Arrange
        String content = "Hello world";

        // Act
        List<String> mentions = service.extractMentions(content);

        // Assert
        assertTrue(mentions.isEmpty());
    }

    @Test
    void extractMentions_singleMention() {
        // Arrange
        String content = "Hello @user";

        // Act
        List<String> mentions = service.extractMentions(content);

        // Assert
        assertEquals(1, mentions.size());
        assertEquals("user", mentions.get(0));
    }

    @Test
    void extractMentions_multipleMentions() {
        // Arrange
        String content = "@user1 hello @user2 and @user3";

        // Act
        List<String> mentions = service.extractMentions(content);

        // Assert
        assertEquals(3, mentions.size());
        assertTrue(mentions.contains("user1"));
        assertTrue(mentions.contains("user2"));
        assertTrue(mentions.contains("user3"));
    }

    @Test
    void extractMentions_withSpecialChars() {
        // Arrange
        String content = "@user_name @user-name @user123";

        // Act
        List<String> mentions = service.extractMentions(content);

        // Assert
        assertEquals(3, mentions.size());
        assertTrue(mentions.contains("user_name"));
        assertTrue(mentions.contains("user"));
        assertTrue(mentions.contains("user123"));
    }
}