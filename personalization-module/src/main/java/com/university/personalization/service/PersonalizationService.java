package com.university.personalization.service;
import com.university.personalization.repository.PersonalizationRepository;
import com.university.personalization.entity.PersonalizationEntity;
import com.university.personalization.dto.*;
import org.springframework.stereotype.Service;
@Service
public class PersonalizationService {
    private final PersonalizationRepository repository;
    public PersonalizationService(PersonalizationRepository repository) { this.repository = repository; }
        public void personalize(UserRecord record) { System.out.println("Personalizing for " + record.userId()); }
}
