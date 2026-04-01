package com.xlack.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.xlack.service.MapperService;
import com.xlack.service.NotificationService;
import com.xlack.service.dto.NotificationDTO;
import com.xlack.service.repository.NotificationRepository;
import com.xlack.service.repository.model.Notification;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final MapperService mapperService;

    @Override
    public List<NotificationDTO> getNotificationsByUserId(String userId) {
        log.info("getNotificationsByUserId: userId={}", userId);
        List<Notification> notifications = notificationRepository.findByUserId(userId);
        return notifications.stream()
                .map(mapperService::mapToNotificationDTO)
                .collect(Collectors.toList());
    }
}