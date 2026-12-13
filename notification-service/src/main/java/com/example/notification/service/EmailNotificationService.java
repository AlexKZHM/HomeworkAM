package com.example.notification.service;

import com.example.notification.dto.OperationType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {

    private final JavaMailSender mailSender;
    private final MessageService messageService;

    @Value("${spring.mail.username:no-reply@example.com}")
    private String fromEmail;

    public EmailNotificationService(JavaMailSender mailSender, MessageService messageService) {
        this.mailSender = mailSender;
        this.messageService = messageService;
    }

    @Override
    public void sendNotification(OperationType operation, String email) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom((fromEmail != null) ? fromEmail : "no-reply@example.com");
        message.setTo(email);
        message.setSubject("Уведомление от сайта");
        message.setText(messageService.getMessage(operation));
        mailSender.send(message);
    }
}
