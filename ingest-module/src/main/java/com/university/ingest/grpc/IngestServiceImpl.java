package com.university.ingest.grpc;
import com.university.ingest.service.IngestService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class IngestServiceImpl extends com.university.grpc.IngestServiceGrpc.IngestServiceImplBase {
    private final IngestService service;
    public IngestServiceImpl(IngestService service) { this.service = service; }
        @Override
    public void ingestDocuments(com.university.grpc.IngestRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) {
        String msg = service.ingest(new com.university.ingest.dto.IngestRequestRecord("1", "Doc", request.getPayloadJson()));
        responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).setMessage(msg).build());
        responseObserver.onCompleted();
    }
    @Override public void indexCourses(com.university.grpc.IngestRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void indexFacultyProfiles(com.university.grpc.IngestRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void indexResearchPapers(com.university.grpc.IngestRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void updateIndex(com.university.grpc.UpdateRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void deleteFromIndex(com.university.grpc.DeleteRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
}
