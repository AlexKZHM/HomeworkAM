package com.example.homework.controller;

import com.example.homework.service.NotificationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationCheckController {

    private final NotificationService notificationService;
    private final String welcomeMessage;

    public NotificationCheckController(NotificationService notificationService,
                                       @Value("${app.welcome-message:not set}") String welcomeMessage) {
        this.notificationService = notificationService;
        this.welcomeMessage = welcomeMessage;
    }

    @GetMapping("/api/notification-status")
    public String notificationStatus() {
        return notificationService.callNotification();
    }

    @GetMapping("/api/config-info")
    public String configInfo() {
        return welcomeMessage;
    }
}
