package com.university.filter.grpc;

import com.university.document.entity.DocumentEntity;
import com.university.filter.service.FilterService;
import com.university.grpc.DocumentResponse;
import com.university.grpc.FilterRequest;
import com.university.grpc.FilterResponse;
import com.university.grpc.FilterServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@GrpcService
public class FilterServiceImpl extends FilterServiceGrpc.FilterServiceImplBase {
    
    private final FilterService service;

    public FilterServiceImpl(FilterService service) {
        this.service = service;
    }

    @Override
    public void applyFilters(FilterRequest request, StreamObserver<FilterResponse> responseObserver) {
        try {
            List<DocumentEntity> entities;
            
            if (!request.getDepartment().isEmpty()) {
                entities = service.filterByDepartment(request.getDepartment());
            } else if (!request.getLocation().isEmpty()) {
                entities = service.filterByLocation(request.getLocation());
            } else {
                entities = new ArrayList<>();
            }

            List<DocumentResponse> results = entities.stream()
                    .map(entity -> DocumentResponse.newBuilder()
                            .setId(entity.getId().toString())
                            .setTitle(entity.getTitle())
                            .setUniversity(entity.getUniversityName())
                            .setContent(entity.getContent())
                            .setLocation(entity.getLocation())
                            .setRanking(entity.getRanking() != null ? entity.getRanking() : 0.0)
                            .setDepartment(entity.getDepartment() != null ? entity.getDepartment() : "")
                            .build())
                    .collect(Collectors.toList());

            FilterResponse response = FilterResponse.newBuilder()
                    .addAllResults(results)
                    .setTotalHits(results.size())
                    .build();

            responseObserver.onNext(response);
        } catch (Exception e) {
            e.printStackTrace();
        }
        responseObserver.onCompleted();
    }
}
