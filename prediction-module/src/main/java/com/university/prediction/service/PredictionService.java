package com.university.prediction.service;
import com.university.prediction.repository.PredictionRepository;
import com.university.prediction.entity.PredictionEntity;
import com.university.prediction.dto.*;
import org.springframework.stereotype.Service;
@Service
public class PredictionService {
    private final PredictionRepository repository;
    public PredictionService(PredictionRepository repository) { this.repository = repository; }
        public void predict(PredictRecord record) { System.out.println("Predicting " + record.data()); }
}
