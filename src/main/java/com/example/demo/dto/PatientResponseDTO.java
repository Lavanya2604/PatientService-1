package com.example.demo.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponseDTO {

    private Long patientId;

    private String patientName;

    private Integer age;

    private String gender;

    private String phone;

    private String email;

    private String address;

    private String department;

    private String status;

    private LocalDate registrationDate;

    private Boolean returningPatient;
}
