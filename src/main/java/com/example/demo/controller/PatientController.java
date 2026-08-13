package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.PatientRequestDTO;
import com.example.demo.dto.PatientResponseDTO;
import com.example.demo.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patients")
@Validated
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Create Patient
    @PostMapping
    public ResponseEntity<PatientResponseDTO> createPatient(
            @Valid @RequestBody PatientRequestDTO patientRequestDTO) {

        PatientResponseDTO response =
                patientService.createPatient(patientRequestDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Patients
    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {

        List<PatientResponseDTO> patients =
                patientService.getAllPatients();

        return ResponseEntity.ok(patients);
    }

    // Get Patient By Id
    @GetMapping("/{patientId}")
    public ResponseEntity<PatientResponseDTO> getPatientById(
            @PathVariable Long patientId) {

        PatientResponseDTO patient =
                patientService.getPatientById(patientId);

        return ResponseEntity.ok(patient);
    }

    // Update Patient
    @PutMapping("/{patientId}")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable Long patientId,
            @Valid @RequestBody PatientRequestDTO patientRequestDTO) {

        PatientResponseDTO updatedPatient =
                patientService.updatePatient(patientId, patientRequestDTO);

        return ResponseEntity.ok(updatedPatient);
    }

    // Delete Patient
    @DeleteMapping("/{patientId}")
    public ResponseEntity<String> deletePatient(
            @PathVariable Long patientId) {

        String message =
                patientService.deletePatient(patientId);

        return ResponseEntity.ok(message);
    }
}
