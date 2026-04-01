package com.xlack.service.impl;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.xlack.service.repository.ReactionRepository;
import com.xlack.service.repository.model.Reaction;
import com.xlack.service.util.NotificationPublisher;

@ExtendWith(MockitoExtension.class)
class ReactionServiceImplTest {

    @Mock
    private ReactionRepository repository;

    @Mock
    private NotificationPublisher notificationPublisher;

    @InjectMocks
    private ReactionServiceImpl service;

    @Test
    void addReaction_success() {
        String messageId = "msg1";
        String userId = "user1";
        String type = "like";

        when(repository.existsByMessageIdAndUserIdAndType(messageId, userId, type)).thenReturn(false);

        service.addReaction(messageId, userId, type);

        verify(repository).save(any(Reaction.class));
        verify(notificationPublisher).notifyReaction(messageId, type);
    }

    @Test
    void addReaction_alreadyExists() {
        String messageId = "msg1";
        String userId = "user1";
        String type = "like";

        when(repository.existsByMessageIdAndUserIdAndType(messageId, userId, type)).thenReturn(true);

        service.addReaction(messageId, userId, type);

        verify(repository, never()).save(any(Reaction.class));
        verify(notificationPublisher, never()).notifyReaction(messageId, type);
    }
}