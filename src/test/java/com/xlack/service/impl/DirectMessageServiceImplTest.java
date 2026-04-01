package com.xlack.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.xlack.publisher.MessagePublisher;
import com.xlack.service.dto.MessageDTO;
import com.xlack.service.exception.ResourceNotFoundException;
import com.xlack.service.repository.MessageRepository;
import com.xlack.service.repository.UserRepository;
import com.xlack.service.repository.model.Message;
import com.xlack.service.repository.model.User;

@ExtendWith(MockitoExtension.class)
class DirectMessageServiceImplTest {

    @Mock
    private MessageRepository repository;

    @Mock
    private MessagePublisher publisher;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private DirectMessageServiceImpl service;

    @Test
    void sendDirectMessage_success() {
        Long senderId = 1L;
        String receiverId = "receiver";
        String content = "Hello";
        User sender = new User(senderId, "sender");
        User receiver = new User(2L, receiverId);
        Message message = new Message(content, senderId, "1_2");

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(userRepository.findByUsername(receiverId)).thenReturn(Optional.of(receiver));
        when(repository.save(any(Message.class))).thenReturn(message);

        MessageDTO result = service.sendDirectMessage(senderId, receiverId, content);

        assertNotNull(result);
        verify(publisher).publishToChannel(message);
    }

    @Test
    void sendDirectMessage_senderNotFound() {
        Long senderId = 1L;
        String receiverId = "receiver";
        String content = "Hello";

        when(userRepository.findById(senderId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.sendDirectMessage(senderId, receiverId, content));
    }

    @Test
    void sendDirectMessage_receiverNotFound() {
        Long senderId = 1L;
        String receiverId = "receiver";
        String content = "Hello";
        User sender = new User(senderId, "sender");

        when(userRepository.findById(senderId)).thenReturn(Optional.of(sender));
        when(userRepository.findByUsername(receiverId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.sendDirectMessage(senderId, receiverId, content));
    }
}