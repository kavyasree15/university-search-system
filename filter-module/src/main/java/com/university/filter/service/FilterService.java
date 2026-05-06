package com.university.filter.service;
import com.university.filter.repository.FilterRepository;
import com.university.filter.entity.FilterEntity;
import com.university.filter.dto.*;
import org.springframework.stereotype.Service;
@Service
public class FilterService {
    private final FilterRepository repository;
    public FilterService(FilterRepository repository) { this.repository = repository; }
        public void apply(FilterRecord record) { System.out.println("Filtering " + record.field()); }
}
