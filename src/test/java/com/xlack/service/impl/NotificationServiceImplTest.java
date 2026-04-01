package com.xlack.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.xlack.service.MapperService;
import com.xlack.service.dto.NotificationDTO;
import com.xlack.service.repository.NotificationRepository;
import com.xlack.service.repository.model.Notification;

@ExtendWith(MockitoExtension.class)
class NotificationServiceImplTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private MapperService mapperService;

    @InjectMocks
    private NotificationServiceImpl service;

    @Test
    void getNotificationsByUserId() {
        // Arrange
        String userId = "user1";
        Notification notification1 = new Notification(userId, "Message 1");
        notification1.setId(1L);
        notification1.setReadIn(false);
        notification1.setCreatedAt(LocalDateTime.now());

        Notification notification2 = new Notification(userId, "Message 2");
        notification2.setId(2L);
        notification2.setReadIn(true);
        notification2.setCreatedAt(LocalDateTime.now());

        List<Notification> notifications = Arrays.asList(notification1, notification2);

        NotificationDTO dto1 = new NotificationDTO();
        dto1.setId(1L);
        dto1.setUserId(userId);
        dto1.setMessage("Message 1");
        dto1.setRead(false);

        NotificationDTO dto2 = new NotificationDTO();
        dto2.setId(2L);
        dto2.setUserId(userId);
        dto2.setMessage("Message 2");
        dto2.setRead(true);

        when(notificationRepository.findByUserId(userId)).thenReturn(notifications);
        when(mapperService.mapToNotificationDTO(notification1)).thenReturn(dto1);
        when(mapperService.mapToNotificationDTO(notification2)).thenReturn(dto2);

        // Act
        List<NotificationDTO> result = service.getNotificationsByUserId(userId);

        // Assert
        assertEquals(2, result.size());
        assertEquals(dto1, result.get(0));
        assertEquals(dto2, result.get(1));
        verify(notificationRepository).findByUserId(userId);
        verify(mapperService).mapToNotificationDTO(notification1);
        verify(mapperService).mapToNotificationDTO(notification2);
    }

    @Test
    void getNotificationsByUserId_noNotifications() {
        // Arrange
        String userId = "user1";
        List<Notification> notifications = Arrays.asList();

        when(notificationRepository.findByUserId(userId)).thenReturn(notifications);

        // Act
        List<NotificationDTO> result = service.getNotificationsByUserId(userId);

        // Assert
        assertTrue(result.isEmpty());
        verify(notificationRepository).findByUserId(userId);
        verify(mapperService, never()).mapToNotificationDTO(any());
    }
}