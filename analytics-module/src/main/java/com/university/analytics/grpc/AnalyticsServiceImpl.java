package com.university.analytics.grpc;
import com.university.analytics.service.AnalyticsService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class AnalyticsServiceImpl extends com.university.grpc.AnalyticsServiceGrpc.AnalyticsServiceImplBase {
    private final AnalyticsService service;
    public AnalyticsServiceImpl(AnalyticsService service) { this.service = service; }
        @Override public void getSearchAnalytics(com.university.grpc.AnalyticsRequest request, io.grpc.stub.StreamObserver<com.university.grpc.AnalyticsResponse> responseObserver) { responseObserver.onNext(com.university.grpc.AnalyticsResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void getPopularQueries(com.university.grpc.PopularityRequest request, io.grpc.stub.StreamObserver<com.university.grpc.PopularityResponse> responseObserver) { responseObserver.onNext(com.university.grpc.PopularityResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void getUserEngagement(com.university.grpc.EngagementRequest request, io.grpc.stub.StreamObserver<com.university.grpc.EngagementResponse> responseObserver) { responseObserver.onNext(com.university.grpc.EngagementResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void getContentPerformance(com.university.grpc.PerformanceRequest request, io.grpc.stub.StreamObserver<com.university.grpc.PerformanceResponse> responseObserver) { responseObserver.onNext(com.university.grpc.PerformanceResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
