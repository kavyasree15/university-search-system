package com.university.document.grpc;
import com.university.document.service.DocumentService;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class DocumentServiceImpl extends com.university.grpc.DocumentServiceGrpc.DocumentServiceImplBase {
    private final DocumentService service;
    public DocumentServiceImpl(DocumentService service) { this.service = service; }
        @Override public void uploadDocument(com.university.grpc.DocumentUploadRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void updateMetadata(com.university.grpc.MetadataUpdateRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void tagDocument(com.university.grpc.TagRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void classifyDocument(com.university.grpc.ClassifyRequest request, io.grpc.stub.StreamObserver<com.university.grpc.StatusResponse> responseObserver) { responseObserver.onNext(com.university.grpc.StatusResponse.newBuilder().setSuccess(true).build()); responseObserver.onCompleted(); }
    @Override public void getDocumentDetails(com.university.grpc.DocumentIdRequest request, io.grpc.stub.StreamObserver<com.university.grpc.DocumentDataResponse> responseObserver) { responseObserver.onNext(com.university.grpc.DocumentDataResponse.newBuilder().build()); responseObserver.onCompleted(); }
}
