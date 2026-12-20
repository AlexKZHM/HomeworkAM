package com.example.homework.service;

import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NotificationService {

    private final RestTemplate restTemplate;
    private final CircuitBreakerFactory circuitBreakerFactory;

    public NotificationService(RestTemplate restTemplate,
            CircuitBreakerFactory circuitBreakerFactory) {
        this.restTemplate = restTemplate;
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public String callNotification() {
        return circuitBreakerFactory
                .create("notificationService")
                .run(
                        () -> restTemplate.getForObject(
                                "http://notification-service/ping", String.class),
                        throwable -> "FALLBACK: notification-service недоступен ("
                        + throwable.getClass().getSimpleName() + ")"
                );
    }
}
