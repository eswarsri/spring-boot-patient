package com.ecare.patient.service.impl;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.ecare.patient.entity.Patient;
import com.ecare.patient.repository.PatientRepository;
import com.ecare.patient.service.PatientService;
import com.ecare.patient.dto.PatientRequestDTO;
import com.ecare.patient.dto.PatientResponseDTO;
import com.ecare.patient.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO request) {
        Patient patient = Patient.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .build();

        Patient saved = repository.save(patient);

        return PatientResponseDTO.builder()
                .id(saved.getId())
                .fullName(saved.getFirstName() + " " + saved.getLastName())
                .email(saved.getEmail())
                .phone(saved.getPhone())
                .build();
    }

    @Override
    public PatientResponseDTO getPatient(Long id) {
        Patient patient = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        return PatientResponseDTO.builder()
                .id(patient.getId())
                .fullName(patient.getFirstName() + " " + patient.getLastName())
                .email(patient.getEmail())
                .phone(patient.getPhone())
                .build();
    }

    @Override
    public java.util.List<PatientResponseDTO> getAllPatients() {
        return repository.findAll().stream()
                .map(patient -> PatientResponseDTO.builder()
                        .id(patient.getId())
                        .fullName(patient.getFirstName() + " " + patient.getLastName())
                        .email(patient.getEmail())
                        .phone(patient.getPhone())
                        .build())
                .toList();
    }

    @Override
    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO request) {
        Patient patient = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());

        Patient saved = repository.save(patient);

        return PatientResponseDTO.builder()
                .id(saved.getId())
                .fullName(saved.getFirstName() + " " + saved.getLastName())
                .email(saved.getEmail())
                .phone(saved.getPhone())
                .build();
    }

    @Override
    public void deletePatient(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found");
        }
        repository.deleteById(id);
    }
}