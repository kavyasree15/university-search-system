package com.university.ranking.service;
import com.university.ranking.repository.RankingRepository;
import com.university.ranking.entity.RankingEntity;
import com.university.ranking.dto.*;
import org.springframework.stereotype.Service;
@Service
public class RankingService {
    private final RankingRepository repository;
    public RankingService(RankingRepository repository) { this.repository = repository; }
        public double score(RankingRecord record) {
        return record.tfIdf() * 0.7 + record.popularity() * 0.3;
    }
}
