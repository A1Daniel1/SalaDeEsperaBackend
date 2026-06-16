package edu.eci.arsw.hospital.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientResponseException;

import edu.eci.arsw.hospital.HospitalApplication;
import edu.eci.arsw.hospital.HospitalRequest;
import edu.eci.arsw.hospital.service.HospitalGrpcServer;

@RestController
@RequestMapping("/turnos")

public class PacienteController {
    @GetMapping("/ping")
    public String ping() {
        return "hola mundo!";
    }

    @PostMapping("/tomarTurno")
    public HospitalRequest tomarTurno() {
        HospitalGrpcServer.main(null);
    }
}
