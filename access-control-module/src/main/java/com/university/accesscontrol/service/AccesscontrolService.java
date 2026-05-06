package com.university.accesscontrol.service;
import com.university.accesscontrol.repository.AccesscontrolRepository;
import com.university.accesscontrol.entity.AccesscontrolEntity;
import com.university.accesscontrol.dto.*;
import org.springframework.stereotype.Service;
@Service
public class AccesscontrolService {
    private final AccesscontrolRepository repository;
    public AccesscontrolService(AccesscontrolRepository repository) { this.repository = repository; }
        public boolean check(PolicyRecord record) { return true; }
}
