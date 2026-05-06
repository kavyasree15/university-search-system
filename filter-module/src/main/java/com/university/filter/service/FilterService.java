package com.university.filter.service;

import com.university.document.entity.DocumentEntity;
import com.university.document.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FilterService {
    private final DocumentRepository documentRepository;

    public FilterService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<DocumentEntity> filterByDepartment(String department) {
        return documentRepository.findByDepartmentContainingIgnoreCase(department);
    }

    public List<DocumentEntity> filterByLocation(String location) {
        return documentRepository.findByLocationContainingIgnoreCase(location);
    }
}
