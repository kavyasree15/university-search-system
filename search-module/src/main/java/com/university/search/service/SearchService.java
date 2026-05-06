package com.university.search.service;

import com.university.document.entity.DocumentEntity;
import com.university.document.repository.DocumentRepository;
import com.university.ranking.service.RankingService;
import com.university.notification.service.NotificationService;
import com.university.abusedetection.service.AbuseDetectionService;
import com.university.analytics.service.AnalyticsService;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {
    private final DocumentRepository documentRepository;
    private final RankingService rankingService;
    private final NotificationService notificationService;
    private final AbuseDetectionService abuseDetectionService;
    private final AnalyticsService analyticsService;

    public SearchService(DocumentRepository documentRepository, 
                         RankingService rankingService,
                         NotificationService notificationService,
                         AbuseDetectionService abuseDetectionService,
                         AnalyticsService analyticsService) {
        this.documentRepository = documentRepository;
        this.rankingService = rankingService;
        this.notificationService = notificationService;
        this.abuseDetectionService = abuseDetectionService;
        this.analyticsService = analyticsService;
    }

    public List<DocumentEntity> search(String query) {
        // 1. Check for Abuse FIRST
        if (abuseDetectionService.isAbusive(query)) {
            notificationService.sendAlert("⚠️ SECURITY ALERT: Abusive search attempt blocked!");
            return new ArrayList<>();
        }

        // 2. Notify & Analytics
        notificationService.sendAlert("Search performed for query: " + query);
        analyticsService.recordQuery(query); // RECORD FOR TRENDS

        // 3. Get raw results from database
        List<DocumentEntity> rawResults = documentRepository
                .findByUniversityNameContainingIgnoreCaseOrContentContainingIgnoreCase(query, query);
        
        // 4. Pass them to the Ranking module to be sorted
        return rankingService.rankResults(rawResults);
    }
}
