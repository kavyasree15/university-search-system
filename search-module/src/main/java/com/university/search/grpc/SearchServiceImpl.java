package com.university.search.grpc;

import com.university.document.entity.DocumentEntity;
import com.university.grpc.DocumentResponse;
import com.university.grpc.SearchRequest;
import com.university.grpc.SearchResponse;
import com.university.grpc.SearchServiceGrpc;
import com.university.search.service.SearchService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.List;
import java.util.stream.Collectors;

@GrpcService
public class SearchServiceImpl extends SearchServiceGrpc.SearchServiceImplBase {
    
    private final SearchService service;

    public SearchServiceImpl(SearchService service) {
        this.service = service;
    }

    @Override
    public void executeSearch(SearchRequest request, StreamObserver<SearchResponse> responseObserver) {
        try {
            List<DocumentEntity> entities = service.search(request.getQuery());
            
            List<DocumentResponse> results = entities.stream()
                    .map(entity -> {
                        System.out.println("DEBUG: Result Dept = " + entity.getDepartment());
                        return DocumentResponse.newBuilder()
                            .setId(entity.getId().toString())
                            .setTitle(entity.getTitle())
                            .setUniversity(entity.getUniversityName())
                            .setContent(entity.getContent())
                            .setLocation(entity.getLocation())
                            .setRanking(entity.getRanking() != null ? entity.getRanking() : 0.0)
                            .setDepartment(entity.getDepartment() != null ? entity.getDepartment() : "")
                            .build();
                    })
                    .collect(Collectors.toList());

            SearchResponse response = SearchResponse.newBuilder()
                    .addAllResults(results)
                    .setTotalHits(results.size())
                    .build();

            responseObserver.onNext(response);
        } catch (Exception e) {
            System.err.println("Search failed: " + e.getMessage());
            e.printStackTrace();
            responseObserver.onNext(SearchResponse.newBuilder().build());
        }
        responseObserver.onCompleted();
    }
}
