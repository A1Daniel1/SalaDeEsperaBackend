package edu.eci.arsw.hospital.service;

import edu.eci.arsw.hospital.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HospitalClient {
    public static void main(String[] args) {
        ManagedChannel hospitalChannel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext().build();

        HospitalServiceGrpc.HospitalServiceBlockingStub hospitalStub = HospitalServiceGrpc
                .newBlockingStub(hospitalChannel);

        int numberUsers = 3;
        int actual = 0;

        executor = Executors.newFixedThreadPool(numberUsers);

        executor.execute((tomarTurno) -> {
            HospitalResponse turno = hospitalStub.getTurno(actual);
            actual++;
        });

        hospitalChannel.shutdown();
    }

}
