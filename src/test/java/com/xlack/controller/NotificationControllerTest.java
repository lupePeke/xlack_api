package com.xlack.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.xlack.service.NotificationService;
import com.xlack.service.dto.NotificationDTO;


@ExtendWith(MockitoExtension.class)
class NotificationControllerTest {

    private MockMvc mockMvc;

    @Mock
    private NotificationService notificationService;

    private NotificationDTO testNotification1;
    private NotificationDTO testNotification2;
    private String testUserId;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new NotificationController(notificationService)).build();
        
        testUserId = "user-1";

        testNotification1 = new NotificationDTO();
        testNotification1.setId(1L);
        testNotification1.setUserId(testUserId);
        testNotification1.setMessage("You have a new message");

        testNotification2 = new NotificationDTO();
        testNotification2.setId(2L);
        testNotification2.setUserId(testUserId);
        testNotification2.setMessage("You were mentioned in #general");
    }

  
    @Test
    void getNotifications_success() throws Exception {
        List<NotificationDTO> notifications = Arrays.asList(testNotification1, testNotification2);
        when(notificationService.getNotificationsByUserId(testUserId))
                .thenReturn(notifications);

        mockMvc.perform(get("/api/v1/notifications/" + testUserId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].message").value("You have a new message"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].message").value("You were mentioned in #general"));

        verify(notificationService, times(1)).getNotificationsByUserId(testUserId);
    }

    @Test
    void getNotifications_empty() throws Exception {
        when(notificationService.getNotificationsByUserId(testUserId))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/notifications/" + testUserId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));

        verify(notificationService, times(1)).getNotificationsByUserId(testUserId);
    }

    @Test
    void getNotifications_singleNotification() throws Exception {
        List<NotificationDTO> notifications = Arrays.asList(testNotification1);
        when(notificationService.getNotificationsByUserId(testUserId))
                .thenReturn(notifications);

        mockMvc.perform(get("/api/v1/notifications/" + testUserId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].message").value("You have a new message"));

        verify(notificationService, times(1)).getNotificationsByUserId(testUserId);
    }

    @Test
    void getNotifications_multipleNotifications() throws Exception {
        NotificationDTO notification3 = new NotificationDTO();
        notification3.setId(3L);
        notification3.setUserId(testUserId);
        notification3.setMessage("Someone reacted to your message");

        NotificationDTO notification4 = new NotificationDTO();
        notification4.setId(4L);
        notification4.setUserId(testUserId);
        notification4.setMessage("You were invited to #announcements");

        List<NotificationDTO> notifications = Arrays.asList(
                testNotification1,
                testNotification2,
                notification3,
                notification4
        );
        when(notificationService.getNotificationsByUserId(testUserId))
                .thenReturn(notifications);

        mockMvc.perform(get("/api/v1/notifications/" + testUserId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(4))
                .andExpect(jsonPath("$[0].message").value("You have a new message"))
                .andExpect(jsonPath("$[1].message").value("You were mentioned in #general"))
                .andExpect(jsonPath("$[2].message").value("Someone reacted to your message"))
                .andExpect(jsonPath("$[3].message").value("You were invited to #announcements"));

        verify(notificationService, times(1)).getNotificationsByUserId(testUserId);
    }

    @Test
    void getNotifications_differentUserIds() throws Exception {
        String userId1 = "user-1";
        String userId2 = "user-2";

        NotificationDTO user2Notification = new NotificationDTO();
        user2Notification.setId(10L);
        user2Notification.setUserId(userId2);
        user2Notification.setMessage("Message for user 2");

        List<NotificationDTO> user1Notifications = Arrays.asList(testNotification1);
        List<NotificationDTO> user2Notifications = Arrays.asList(user2Notification);

        when(notificationService.getNotificationsByUserId(userId1))
                .thenReturn(user1Notifications);
        when(notificationService.getNotificationsByUserId(userId2))
                .thenReturn(user2Notifications);

        mockMvc.perform(get("/api/v1/notifications/" + userId1)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].userId").value(userId1));

        mockMvc.perform(get("/api/v1/notifications/" + userId2)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].userId").value(userId2));

        verify(notificationService, times(1)).getNotificationsByUserId(userId1);
        verify(notificationService, times(1)).getNotificationsByUserId(userId2);
    }

    @Test
    void getNotifications_withSpecialCharactersInUserId() throws Exception {
        String specialUserId = "user-123_test@domain";
        List<NotificationDTO> notifications = Arrays.asList(testNotification1);

        when(notificationService.getNotificationsByUserId(specialUserId))
                .thenReturn(notifications);

        mockMvc.perform(get("/api/v1/notifications/" + specialUserId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(notificationService, times(1)).getNotificationsByUserId(specialUserId);
    }

    @Test
    void getNotifications_verifyCorrectMethodCalled() throws Exception {
        String userId = "user-123";
        List<NotificationDTO> notifications = Arrays.asList();

        when(notificationService.getNotificationsByUserId(userId))
                .thenReturn(notifications);

        mockMvc.perform(get("/api/v1/notifications/" + userId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(notificationService, times(1)).getNotificationsByUserId(userId);
        verifyNoMoreInteractions(notificationService);
    }
}
