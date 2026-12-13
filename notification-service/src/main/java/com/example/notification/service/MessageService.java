package com.example.notification.service;

import com.example.notification.dto.OperationType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    @Value("${notification.message.create}")
    private String createMessage;

    @Value("${notification.message.delete}")
    private String deleteMessage;

    public String getMessage(OperationType operation) {
        switch (operation) {
            case CREATE:
                return createMessage;
            case DELETE:
                return deleteMessage;
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + operation);
        }
    }
}
