package com.university.accesscontrol.grpc;
import com.university.accesscontrol.service.AccesscontrolService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class AccessControlServiceImpl extends com.university.grpc.AccessControlServiceGrpc.AccessControlServiceImplBase {
    private final AccesscontrolService service;
    public AccessControlServiceImpl(AccesscontrolService service) { this.service = service; }
        @Override public void defineAccessPolicy(com.university.grpc.PolicyRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void assignPermissions(com.university.grpc.PermissionRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void validateAccess(com.university.grpc.AccessValidationRequest request, io.grpc.stub.StreamObserver<com.university.grpc.AccessValidationResponse> responseObserver) { responseObserver.onNext(com.university.grpc.AccessValidationResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void revokeAccess(com.university.grpc.RevokeRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
}
