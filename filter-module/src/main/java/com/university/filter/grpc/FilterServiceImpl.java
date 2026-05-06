package com.university.filter.grpc;
import com.university.filter.service.FilterService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class FilterServiceImpl extends com.university.grpc.FilterServiceGrpc.FilterServiceImplBase {
    private final FilterService service;
    public FilterServiceImpl(FilterService service) { this.service = service; }
        @Override public void applyFilters(com.university.grpc.FilterRequest request, io.grpc.stub.StreamObserver<com.university.grpc.FilterResponse> responseObserver) { responseObserver.onNext(com.university.grpc.FilterResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void getFacetCounts(com.university.grpc.FacetRequest request, io.grpc.stub.StreamObserver<com.university.grpc.FacetResponse> responseObserver) { responseObserver.onNext(com.university.grpc.FacetResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void refineSearch(com.university.grpc.RefineRequest request, io.grpc.stub.StreamObserver<com.university.grpc.FilterResponse> responseObserver) { responseObserver.onNext(com.university.grpc.FilterResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void combineFilters(com.university.grpc.CombineFilterRequest request, io.grpc.stub.StreamObserver<com.university.grpc.FilterResponse> responseObserver) { responseObserver.onNext(com.university.grpc.FilterResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
