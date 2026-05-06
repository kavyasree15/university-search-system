package com.university.queryoptimization.grpc;
import com.university.queryoptimization.service.QueryoptimizationService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class QueryOptimizationServiceImpl extends com.university.grpc.QueryOptimizationServiceGrpc.QueryOptimizationServiceImplBase {
    private final QueryoptimizationService service;
    public QueryOptimizationServiceImpl(QueryoptimizationService service) { this.service = service; }
        @Override public void suggestQuery(com.university.grpc.SuggestionRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SuggestionResponse> responseObserver) { responseObserver.onNext(com.university.grpc.SuggestionResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void autoComplete(com.university.grpc.AutoCompleteRequest request, io.grpc.stub.StreamObserver<com.university.grpc.AutoCompleteResponse> responseObserver) { responseObserver.onNext(com.university.grpc.AutoCompleteResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void correctSpelling(com.university.grpc.SpellingRequest request, io.grpc.stub.StreamObserver<com.university.grpc.SpellingResponse> responseObserver) { responseObserver.onNext(com.university.grpc.SpellingResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void expandQuery(com.university.grpc.ExpansionRequest request, io.grpc.stub.StreamObserver<com.university.grpc.ExpansionResponse> responseObserver) { responseObserver.onNext(com.university.grpc.ExpansionResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
