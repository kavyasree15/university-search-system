package com.university.queryoptimization.service;
import com.university.queryoptimization.repository.QueryoptimizationRepository;
import com.university.queryoptimization.entity.QueryoptimizationEntity;
import com.university.queryoptimization.dto.*;
import org.springframework.stereotype.Service;
@Service
public class QueryoptimizationService {
    private final QueryoptimizationRepository repository;
    public QueryoptimizationService(QueryoptimizationRepository repository) { this.repository = repository; }
        public String optimize(QueryRecord record) { return record.raw().toLowerCase(); }
}
