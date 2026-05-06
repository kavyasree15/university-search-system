package com.university.notification.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendAlert(String message) {
        System.out.println("==========================================");
        System.out.println("🔔 NOTIFICATION ALERT: " + message);
        System.out.println("==========================================");
    }
}
