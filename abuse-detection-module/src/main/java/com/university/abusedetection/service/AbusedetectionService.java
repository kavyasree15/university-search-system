package com.university.abusedetection.service;
import com.university.abusedetection.repository.AbusedetectionRepository;
import com.university.abusedetection.entity.AbusedetectionEntity;
import com.university.abusedetection.dto.*;
import org.springframework.stereotype.Service;
@Service
public class AbusedetectionService {
    private final AbusedetectionRepository repository;
    public AbusedetectionService(AbusedetectionRepository repository) { this.repository = repository; }
        public boolean isAbusive(AbuseRecord record) { return false; }
}
