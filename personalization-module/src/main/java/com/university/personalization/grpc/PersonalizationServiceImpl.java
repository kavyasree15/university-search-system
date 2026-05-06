package com.university.personalization.grpc;
import com.university.personalization.service.PersonalizationService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class PersonalizationServiceImpl extends com.university.grpc.PersonalizationServiceGrpc.PersonalizationServiceImplBase {
    private final PersonalizationService service;
    public PersonalizationServiceImpl(PersonalizationService service) { this.service = service; }
        @Override public void trackUserSearch(com.university.grpc.TrackEventRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void buildUserProfile(com.university.grpc.UserProfileRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void recommendContent(com.university.grpc.RecommendationRequest request, io.grpc.stub.StreamObserver<com.university.grpc.RecommendationResponse> responseObserver) { responseObserver.onNext(com.university.grpc.RecommendationResponse.newBuilder().build()); responseObserver.onCompleted(); }
    @Override public void getPersonalizedResults(com.university.grpc.PersonalizedResultRequest request, io.grpc.stub.StreamObserver<com.university.grpc.RecommendationResponse> responseObserver) { responseObserver.onNext(com.university.grpc.RecommendationResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
