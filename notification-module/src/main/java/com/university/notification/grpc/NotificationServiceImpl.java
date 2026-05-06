package com.university.notification.grpc;
import com.university.notification.service.NotificationService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class NotificationServiceImpl extends com.university.grpc.NotificationServiceGrpc.NotificationServiceImplBase {
    private final NotificationService service;
    public NotificationServiceImpl(NotificationService service) { this.service = service; }
        @Override public void logSearchEvent(com.university.grpc.LogRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void sendSearchAlert(com.university.grpc.AlertRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void notifyNewContent(com.university.grpc.NewContentRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void getNotifications(com.university.grpc.NotificationListRequest request, io.grpc.stub.StreamObserver<com.university.grpc.NotificationListResponse> responseObserver) { responseObserver.onNext(com.university.grpc.NotificationListResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
