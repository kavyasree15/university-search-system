package com.university.personalization.service;

import com.university.document.entity.DocumentEntity;
import com.university.document.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonalizationService {
    private final DocumentRepository documentRepository;

    public PersonalizationService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<DocumentEntity> getPersonalizedResults(String role) {
        System.out.println("DEBUG: Personalizing results for ROLE: " + role);
        
        if ("STUDENT".equalsIgnoreCase(role)) {
            // Students get top ranked universities
            return documentRepository.findAll().stream()
                    .filter(d -> d.getRanking() != null && d.getRanking() <= 10.0)
                    .toList();
        } else if ("RESEARCHER".equalsIgnoreCase(role)) {
            // Researchers get content related to research
            return documentRepository.findByUniversityNameContainingIgnoreCaseOrContentContainingIgnoreCase("Research", "Research");
        } else {
            // Default/Admin: Return everything
            return documentRepository.findAll();
        }
    }
}
