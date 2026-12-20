package com.example.notification.service;

import com.example.notification.dto.OperationType;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final MessageSource messageSource;

    public MessageService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String getMessage(OperationType operation) {
        switch (operation) {
            case CREATE:
                return messageSource.getMessage("notification.message.create", null, Locale.getDefault());
            case DELETE:
                return messageSource.getMessage("notification.message.delete", null, Locale.getDefault());
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + operation);
        }
    }
}
