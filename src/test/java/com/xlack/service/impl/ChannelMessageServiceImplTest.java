package com.xlack.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.xlack.publisher.MessagePublisher;
import com.xlack.service.exception.ResourceNotFoundException;
import com.xlack.service.exception.UserNotInChannelException;
import com.xlack.service.repository.ChannelMemberRepository;
import com.xlack.service.repository.MessageRepository;
import com.xlack.service.repository.NotificationRepository;
import com.xlack.service.repository.UserRepository;
import com.xlack.service.repository.model.Message;
import com.xlack.service.repository.model.Notification;
import com.xlack.service.repository.model.User;
import com.xlack.service.util.NotificationPublisher;
import com.xlack.service.UserMentionService;
import com.xlack.service.dto.MessageDTO;

@ExtendWith(MockitoExtension.class)
class ChannelMessageServiceImplTest {

    @Mock
    private MessagePublisher publisher;

    @Mock
    private MessageRepository repository;

    @Mock
    private UserMentionService mentionService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private NotificationPublisher notificationPublisher;

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private ChannelMemberRepository channelMemberRepository;

    @InjectMocks
    private ChannelMessageServiceImpl service;

    @Test
    void sendMessage_success() {
        Long senderId = 1L;
        String channelId = "channel1";
        String content = "Hello @user";
        String parentId = null;
        User sender = new User(senderId, "sender");
        Message message = new Message(content, senderId, "sender", channelId, null);

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(channelMemberRepository.existsByUserIdAndChannelId(senderId, channelId)).thenReturn(true);
        when(repository.save(any(Message.class))).thenReturn(message);
        when(mentionService.extractMentions(content)).thenReturn(Arrays.asList("user"));

        MessageDTO result = service.sendMessage(content, senderId, channelId, parentId);

        assertNotNull(result);
        verify(publisher).publishToChannel(message);
        verify(notificationRepository).save(any(Notification.class));
    }

    @Test
    void sendMessage_userNotFound() {
        Long senderId = 1L;
        String channelId = "channel1";
        String content = "Hello";

        when(userRepository.findById(senderId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.sendMessage(content, senderId, channelId, null));
    }

    @Test
    void sendMessage_userNotInChannel() {
        Long senderId = 1L;
        String channelId = "channel1";
        String content = "Hello";
        User sender = new User(senderId, "sender");

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(channelMemberRepository.existsByUserIdAndChannelId(senderId, channelId)).thenReturn(false);

        assertThrows(UserNotInChannelException.class, () -> service.sendMessage(content, senderId, channelId, null));
    }

    @Test
    void sendMessage_parentNotFound() {
        Long senderId = 1L;
        String channelId = "channel1";
        String content = "Hello";
        String parentId = "parent1";
        User sender = new User(senderId, "sender");

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(channelMemberRepository.existsByUserIdAndChannelId(senderId, channelId)).thenReturn(true);
        when(repository.findById(parentId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.sendMessage(content, senderId, channelId, parentId));
    }
}