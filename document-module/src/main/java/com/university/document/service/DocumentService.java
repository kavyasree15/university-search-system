package com.university.document.service;

import com.university.document.entity.DocumentEntity;
import com.university.document.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DocumentService {
    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public void saveDocument(DocumentEntity document) {
        documentRepository.save(document);
    }

    public List<DocumentEntity> searchByKeyword(String keyword) {
        return documentRepository.findByContentContainingIgnoreCase(keyword);
    }
    
    public List<DocumentEntity> findAll() {
        return documentRepository.findAll();
    }
}
