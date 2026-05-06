package com.university.analytics.service;
import com.university.analytics.repository.AnalyticsRepository;
import com.university.analytics.entity.AnalyticsEntity;
import com.university.analytics.dto.*;
import org.springframework.stereotype.Service;
@Service
public class AnalyticsService {
    private final AnalyticsRepository repository;
    public AnalyticsService(AnalyticsRepository repository) { this.repository = repository; }
        public void track(StatRecord record) { System.out.println(record.metric()); }
}
