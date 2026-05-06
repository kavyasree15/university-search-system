package com.university.notification.service;
import com.university.notification.repository.NotificationRepository;
import com.university.notification.entity.NotificationEntity;
import com.university.notification.dto.*;
import org.springframework.stereotype.Service;
@Service
public class NotificationService {
    private final NotificationRepository repository;
    public NotificationService(NotificationRepository repository) { this.repository = repository; }
        public void notifyUser(NotifyRecord record) { System.out.println(record.msg()); }
}
