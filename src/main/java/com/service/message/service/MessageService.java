package com.service.message.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    @Value("${app.greeting}")
    private String message;

    private final NotificationService notificationService;

    private final ObjectMapper objectMapper;

    public MessageService(@Qualifier("emailNotificationService") NotificationService notificationService, ObjectMapper objectMapper) {
        this.notificationService = notificationService;
        this.objectMapper = objectMapper;
    }

    public String getMessage() {
        return message;
    }
}
