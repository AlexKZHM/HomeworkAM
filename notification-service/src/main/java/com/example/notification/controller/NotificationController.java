package com.example.notification.controller;

import com.example.notification.dto.OperationType;
import com.example.notification.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<String> sendDirect(@RequestParam OperationType operation,
            @RequestParam String email) {
        notificationService.sendNotification(operation, email);
        return ResponseEntity.ok("Письмо отправлено");
    }
}
