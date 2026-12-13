package com.example.notification.service;

import com.example.notification.dto.OperationType;

/**
 * Сервис отправки уведомлений пользователям.
 */
public interface NotificationService {

    /**
     * Отправляет email-уведомление в зависимости от типа операции.
     *
     * @param operation тип операции (CREATE/DELETE)
     * @param email адрес получателя
     */
    void sendNotification(OperationType operation, String email);
}
