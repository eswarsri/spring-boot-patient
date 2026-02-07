package com.ecare.patient.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class PatientRequestDTO {

    @NotBlank
    private String firstName;

    @Email
    private String email;

    private String lastName;
    private String phone;
    private LocalDate dateOfBirth;
    private String gender;
}