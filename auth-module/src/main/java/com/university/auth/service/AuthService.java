package com.university.auth.service;
import com.university.auth.repository.AuthRepository;
import com.university.auth.entity.AuthEntity;
import com.university.auth.dto.*;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
    private final AuthRepository repository;
    public AuthService(AuthRepository repository) { this.repository = repository; }
        public String authenticate(AuthRecord record) { return "token123"; }
}
