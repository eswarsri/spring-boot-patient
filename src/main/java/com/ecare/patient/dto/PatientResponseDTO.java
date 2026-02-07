package com.ecare.patient.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class PatientResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
}