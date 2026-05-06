package com.university.ingest.service;

import com.university.document.entity.DocumentEntity;
import com.university.document.repository.DocumentRepository;
import com.university.ingest.dto.IngestRequestRecord;
import com.university.notification.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class IngestService {
    private final DocumentRepository documentRepository;
    private final NotificationService notificationService;

    public IngestService(DocumentRepository documentRepository, NotificationService notificationService) {
        this.documentRepository = documentRepository;
        this.notificationService = notificationService;
    }

    public String ingest(IngestRequestRecord record) {
        DocumentEntity document = new DocumentEntity();
        document.setTitle(record.title());
        document.setUniversityName(record.universityName());
        document.setContent(record.content());
        document.setLocation(record.location());
        document.setRanking(record.ranking());
        document.setDepartment(record.department());

        documentRepository.save(document);
        
        // Trigger notification
        notificationService.sendAlert("New university ingested: " + record.universityName());
        
        return "Successfully ingested document for university: " + record.universityName();
    }
}
