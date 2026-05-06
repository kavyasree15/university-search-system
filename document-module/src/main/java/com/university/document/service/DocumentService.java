package com.university.document.service;
import com.university.document.repository.DocumentRepository;
import com.university.document.entity.DocumentEntity;
import com.university.document.dto.*;
import org.springframework.stereotype.Service;
@Service
public class DocumentService {
    private final DocumentRepository repository;
    public DocumentService(DocumentRepository repository) { this.repository = repository; }
        public void manage(DocRecord record) { System.out.println("Managing doc " + record.id()); }
}
