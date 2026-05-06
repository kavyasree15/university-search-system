package com.university.ingest.grpc;

import com.university.grpc.IngestRequest;
import com.university.grpc.IngestServiceGrpc;
import com.university.grpc.StatusResponse;
import com.university.ingest.dto.IngestRequestRecord;
import com.university.ingest.service.IngestService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class IngestServiceImpl extends IngestServiceGrpc.IngestServiceImplBase {

    private final IngestService service;

    public IngestServiceImpl(IngestService service) {
        this.service = service;
    }

    @Override
    public void ingestDocuments(IngestRequest request, StreamObserver<StatusResponse> responseObserver) {
        try {
            // DEBUG LOGS
            System.out.println("DEBUG: Title = " + request.getTitle());
            System.out.println("DEBUG: UnivName = " + request.getUniversity());
            System.out.println("DEBUG: Content = " + request.getContent());

            IngestRequestRecord record = new IngestRequestRecord(
                    request.getTitle(),
                    request.getUniversity(),
                    request.getContent(),
                    request.getLocation(),
                    request.getRanking(),
                    request.getDepartment()
            );
            
            String msg = service.ingest(record);
            
            responseObserver.onNext(StatusResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage(msg)
                    .build());
        } catch (Exception e) {
            responseObserver.onNext(StatusResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage("Ingestion failed: " + e.getMessage())
                    .build());
        }
        responseObserver.onCompleted();
    }
}
