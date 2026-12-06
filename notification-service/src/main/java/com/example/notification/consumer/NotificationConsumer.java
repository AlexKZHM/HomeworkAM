package com.example.notification.consumer;

import com.example.notification.dto.UserEvent;
import com.example.notification.service.NotificationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    private final NotificationService notificationService;

    public NotificationConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "user-events", groupId = "notification-group")
    public void listen(UserEvent event) {
        System.out.println("Получено событие из Kafka: " + event.getOperation() + " для " + event.getEmail());
        notificationService.sendNotification(event.getOperation(), event.getEmail());
    }
}
