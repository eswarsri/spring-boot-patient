package com.ecare.patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.ecare.patient.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByEmail(String email);
}