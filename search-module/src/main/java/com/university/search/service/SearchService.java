package com.university.search.service;
import com.university.search.repository.SearchRepository;
import com.university.search.entity.SearchEntity;
import com.university.search.dto.*;
import org.springframework.stereotype.Service;
@Service
public class SearchService {
    private final SearchRepository repository;
    public SearchService(SearchRepository repository) { this.repository = repository; }
        public java.util.List<String> execute(SearchRecord record) {
        return java.util.List.of("Result for " + record.query());
    }
}
