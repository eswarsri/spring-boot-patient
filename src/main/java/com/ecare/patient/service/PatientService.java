package com.ecare.patient.service;

import java.util.List;
import com.ecare.patient.dto.PatientRequestDTO;
import com.ecare.patient.dto.PatientResponseDTO;

public interface PatientService {

    PatientResponseDTO createPatient(PatientRequestDTO request);
    PatientResponseDTO getPatient(Long id);
    List<PatientResponseDTO> getAllPatients();
    PatientResponseDTO updatePatient(Long id, PatientRequestDTO request);
    void deletePatient(Long id);
}