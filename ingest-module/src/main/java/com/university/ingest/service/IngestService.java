package com.university.ingest.service;
import com.university.ingest.repository.IngestRepository;
import com.university.ingest.entity.IngestEntity;
import com.university.ingest.dto.*;
import org.springframework.stereotype.Service;
@Service
public class IngestService {
    private final IngestRepository repository;
    public IngestService(IngestRepository repository) { this.repository = repository; }
        public String ingest(IngestRequestRecord record) {
        System.out.println("Ingesting: " + record.title());
        IngestEntity entity = new IngestEntity();
        entity.setName(record.title());
        repository.save(entity);
        return "Indexed " + record.title();
    }
}
