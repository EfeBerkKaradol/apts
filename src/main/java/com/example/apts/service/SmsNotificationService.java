package com.example.apts.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class SmsNotificationService implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(SmsNotificationService.class);

    public void notify(String recipient, String message) {
        log.info("[PROD SMS] → {}: {}", recipient, message);
        // Gerçek SMS API çağrısı
    }
}
