package com.university.queryoptimization.service;

import com.university.document.entity.DocumentEntity;
import com.university.document.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QueryOptimizationService {
    private final DocumentRepository documentRepository;

    public QueryOptimizationService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<String> getSuggestions(String prefix) {
        // Find universities that start with the given prefix
        List<DocumentEntity> entities = documentRepository.findByUniversityNameStartingWithIgnoreCase(prefix);
        
        // Return only the names
        return entities.stream()
                .map(DocumentEntity::getUniversityName)
                .distinct()
                .collect(Collectors.toList());
    }
}
