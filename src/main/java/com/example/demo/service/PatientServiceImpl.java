package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PatientRequestDTO;
import com.example.demo.dto.PatientResponseDTO;
import com.example.demo.entity.Patient;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.PatientRepository;
import com.example.demo.util.Constants;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public PatientServiceImpl(PatientRepository patientRepository, ModelMapper modelMapper) {
        this.patientRepository = patientRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {

        Patient patient = modelMapper.map(patientRequestDTO, Patient.class);

        patient.setRegistrationDate(LocalDate.now());

        Patient savedPatient = patientRepository.save(patient);

        return modelMapper.map(savedPatient, PatientResponseDTO.class);
    }

    @Override
    public List<PatientResponseDTO> getAllPatients() {

        List<Patient> patients = patientRepository.findAll();

        return patients.stream()
                .map(patient -> modelMapper.map(patient, PatientResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public PatientResponseDTO getPatientById(Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(Constants.PATIENT_NOT_FOUND + patientId));

        return modelMapper.map(patient, PatientResponseDTO.class);
    }

    @Override
    public PatientResponseDTO updatePatient(Long patientId, PatientRequestDTO patientRequestDTO) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(Constants.PATIENT_NOT_FOUND + patientId));

        patient.setPatientName(patientRequestDTO.getPatientName());
        patient.setAge(patientRequestDTO.getAge());
        patient.setGender(patientRequestDTO.getGender());
        patient.setPhone(patientRequestDTO.getPhone());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDepartment(patientRequestDTO.getDepartment());
        patient.setStatus(patientRequestDTO.getStatus());
        patient.setReturningPatient(patientRequestDTO.getReturningPatient());

        Patient updatedPatient = patientRepository.save(patient);

        return modelMapper.map(updatedPatient, PatientResponseDTO.class);
    }

    @Override
    public String deletePatient(Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(Constants.PATIENT_NOT_FOUND + patientId));

        patientRepository.delete(patient);

        return Constants.PATIENT_DELETED;
    }

}
