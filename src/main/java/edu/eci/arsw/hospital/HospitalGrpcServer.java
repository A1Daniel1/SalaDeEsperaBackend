package edu.eci.arsw.hospital;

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
        private Map<Integer, HospitalResponse> turno = new HashMap<>();
        private int idUnico = 0;
        private int turnoActual = 0;

        public HospitalServiceImpl() {
            turno.put(idUnico, HospitalResponse.newBuilder()
                    .setNumeroTurno(turnoActual)
                    .setPaciente((paciente) -> {
                        Scanner scanner = new Scanner(System.in);

                        System.out.print("Ingresa tu url: ");
                        String paciente = scanner.nextLine();

                        scanner.close();
                    })
                    .setServicio("General")
                    .setEstado("CREATED"));
        }

        @Override
        public void getTurno(HospitalRequest request, StreamObserver<HospitalResponse> responseObserver) {
            HospitalResponse response = hospital.getOrDefault(request.getId(),
                    HospitalResponse.newBuilder().setEstado("CALLED").build());

            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
    }
}