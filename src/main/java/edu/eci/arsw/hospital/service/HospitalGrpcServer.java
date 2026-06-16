package edu.eci.arsw.hospital.service;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;
import java.util.HashMap;
import java.util.Map;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HospitalGrpcServer {
    public static void main(String[] args) throws Exception {
        Server server = ServerBuilder.forPort(50051)
                .addService(new HospitalServiceImpl())
                .build();

        server.start();
        System.out.println("HospitalService gRPC iniciado en puerto 50051");
        server.awaitTermination();
    }

    static class HospitalServiceImpl extends HospitalServiceGrpc.HospitalServiceImplBase {
        private Map<Integer, HospitalResponse> turnos = new HashMap<>();
        private int idUnico = 0;
        private int turnoActual = 1;

        public HospitalServiceImpl() {
            turnos.put(idUnico, HospitalResponse.newBuilder()
                    .setNumeroTurno(turnoActual)
                    .setPaciente("Paciente X")
                    .setServicio("General")
                    .setEstado("CREATED"));
        }

        public void getTurno(HospitalRequest request, StreamObserver<HospitalResponse> responseObserver) {
            HospitalResponse response = turnos.getOrDefault(request.getId(),
                    HospitalResponse.newBuilder().setEstado("CALLED").build());

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
    }
}