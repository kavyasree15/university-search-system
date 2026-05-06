package com.university.auth.grpc;
import com.university.auth.service.AuthService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class AuthServiceImpl extends com.university.grpc.AuthServiceGrpc.AuthServiceImplBase {
    private final AuthService service;
    public AuthServiceImpl(AuthService service) { this.service = service; }
        @Override public void login(com.university.grpc.LoginRequest request, io.grpc.stub.StreamObserver<com.university.grpc.TokenResponse> responseObserver) { responseObserver.onNext(com.university.grpc.TokenResponse.newBuilder().setAccessToken(service.authenticate(new com.university.auth.dto.AuthRecord(request.getUsername()))).build()); responseObserver.onCompleted(); }
    @Override public void validateToken(com.university.grpc.TokenValidationRequest request, io.grpc.stub.StreamObserver<com.university.grpc.ValidationResponse> responseObserver) { responseObserver.onNext(com.university.grpc.ValidationResponse.newBuilder().setIsValid(true).build()); responseObserver.onCompleted(); }
    @Override public void refreshToken(com.university.grpc.RefreshTokenRequest request, io.grpc.stub.StreamObserver<com.university.grpc.TokenResponse> responseObserver) { responseObserver.onNext(com.university.grpc.TokenResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void logout(com.university.grpc.LogoutRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
}
