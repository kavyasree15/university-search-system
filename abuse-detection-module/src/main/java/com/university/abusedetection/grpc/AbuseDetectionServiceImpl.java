package com.university.abusedetection.grpc;
import com.university.abusedetection.service.AbusedetectionService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class AbuseDetectionServiceImpl extends com.university.grpc.AbuseDetectionServiceGrpc.AbuseDetectionServiceImplBase {
    private final AbusedetectionService service;
    public AbuseDetectionServiceImpl(AbusedetectionService service) { this.service = service; }
        @Override public void detectSearchAbuse(com.university.grpc.AbuseCheckRequest request, io.grpc.stub.StreamObserver<com.university.grpc.AbuseCheckResponse> responseObserver) { responseObserver.onNext(com.university.grpc.AbuseCheckResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void analyzeQueryPatterns(com.university.grpc.PatternRequest request, io.grpc.stub.StreamObserver<com.university.grpc.PatternResponse> responseObserver) { responseObserver.onNext(com.university.grpc.PatternResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void flagSuspiciousUsers(com.university.grpc.FlagRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void getFraudReports(com.university.grpc.ReportRequest request, io.grpc.stub.StreamObserver<com.university.grpc.ReportResponse> responseObserver) { responseObserver.onNext(com.university.grpc.ReportResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
