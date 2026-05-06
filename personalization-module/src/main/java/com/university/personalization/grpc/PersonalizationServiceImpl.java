package com.university.personalization.grpc;

import com.university.common.entity.UserEntity;
import com.university.common.repository.UserRepository;
import com.university.document.entity.DocumentEntity;
import com.university.grpc.DocumentResponse;
import com.university.grpc.PersonalizedResultRequest;
import com.university.grpc.RecommendationResponse;
import com.university.grpc.PersonalizationServiceGrpc;
import com.university.grpc.RecommendationRequest;
import com.university.grpc.StatusResponse;
import com.university.grpc.TrackEventRequest;
import com.university.grpc.UserProfileRequest;
import com.university.personalization.service.PersonalizationService;
import io.grpc.Context;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import java.util.List;
import java.util.stream.Collectors;

@GrpcService
public class PersonalizationServiceImpl extends PersonalizationServiceGrpc.PersonalizationServiceImplBase {
    
    private final PersonalizationService service;
    private final UserRepository userRepository;

    public PersonalizationServiceImpl(PersonalizationService service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @Override
    public void getPersonalizedResults(PersonalizedResultRequest request, StreamObserver<RecommendationResponse> responseObserver) {
        try {
            // 1. Get the current User ID from gRPC Context (set by JwtServerInterceptor)
            String userIdStr = Context.key("userId").get().toString();
            Long userId = Long.parseLong(userIdStr);
            
            // 2. Look up the user to get their Role
            UserEntity user = userRepository.findById(userId).orElseThrow();
            String role = user.getRole().name();
            
            // 3. Get personalized results based on Role
            List<DocumentEntity> entities = service.getPersonalizedResults(role);
            
            // 4. Map to response
            List<DocumentResponse> results = entities.stream()
                    .map(entity -> DocumentResponse.newBuilder()
                            .setId(entity.getId().toString())
                            .setTitle(entity.getTitle())
                            .setUniversity(entity.getUniversityName())
                            .setContent(entity.getContent())
                            .setLocation(entity.getLocation())
                            .setRanking(entity.getRanking() != null ? entity.getRanking() : 0.0)
                            .setDepartment(entity.getDepartment() != null ? entity.getDepartment() : "")
                            .build())
                    .collect(Collectors.toList());

            responseObserver.onNext(RecommendationResponse.newBuilder()
                    .addAllResults(results)
                    .build());
        } catch (Exception e) {
            e.printStackTrace();
            responseObserver.onNext(RecommendationResponse.newBuilder().build());
        }
        responseObserver.onCompleted();
    }

    @Override
    public void trackUserSearch(TrackEventRequest request, StreamObserver<StatusResponse> responseObserver) {
        responseObserver.onNext(StatusResponse.newBuilder().setSuccess(true).build());
        responseObserver.onCompleted();
    }

    @Override
    public void buildUserProfile(UserProfileRequest request, StreamObserver<StatusResponse> responseObserver) {
        responseObserver.onNext(StatusResponse.newBuilder().setSuccess(true).build());
        responseObserver.onCompleted();
    }

    @Override
    public void recommendContent(RecommendationRequest request, StreamObserver<RecommendationResponse> responseObserver) {
        responseObserver.onNext(RecommendationResponse.newBuilder().build());
        responseObserver.onCompleted();
    }
}
