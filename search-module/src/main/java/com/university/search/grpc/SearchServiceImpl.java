package com.university.search.grpc;
import com.university.search.service.SearchService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class SearchServiceImpl extends com.university.grpc.SearchServiceGrpc.SearchServiceImplBase {
    private final SearchService service;
    public SearchServiceImpl(SearchService service) { this.service = service; }
        @Override
    public void executeSearch(com.university.grpc.SearchRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SearchResponse> responseObserver) {
        java.util.List<String> results = service.execute(new com.university.search.dto.SearchRecord(request.getQuery(), 0));
        responseObserver.onNext(com.university.grpc.SearchResponse.newBuilder().addAllResults(results).build());
        responseObserver.onCompleted();
    }
    @Override public void advancedSearch(com.university.grpc.AdvancedSearchRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SearchResponse> responseObserver) { responseObserver.onNext(com.university.grpc.SearchResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void filterSearchResults(com.university.grpc.FilterRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SearchResponse> responseObserver) { responseObserver.onNext(com.university.grpc.SearchResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void paginateResults(com.university.grpc.PaginationRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SearchResponse> responseObserver) { responseObserver.onNext(com.university.grpc.SearchResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void getSearchById(com.university.grpc.SearchIdRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SearchDetailResponse> responseObserver) { responseObserver.onNext(com.university.grpc.SearchDetailResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
