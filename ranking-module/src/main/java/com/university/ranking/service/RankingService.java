package com.university.ranking.service;

import com.university.document.entity.DocumentEntity;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RankingService {

    public List<DocumentEntity> rankResults(List<DocumentEntity> results) {
        // Sort by ranking (ascending: 1.0 is better than 10.0)
        // Handle nulls by putting them at the end
        return results.stream()
                .sorted(Comparator.comparing(DocumentEntity::getRanking, 
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }

    public double score(Object record) {
        return 1.0; // Default score
    }
}
