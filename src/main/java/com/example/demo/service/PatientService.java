package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.PatientRequestDTO;
import com.example.demo.dto.PatientResponseDTO;

public interface PatientService {

    PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO);

    List<PatientResponseDTO> getAllPatients();

    PatientResponseDTO getPatientById(Long patientId);

    PatientResponseDTO updatePatient(Long patientId, PatientRequestDTO patientRequestDTO);

    String deletePatient(Long patientId);

}
