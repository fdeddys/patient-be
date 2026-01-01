package com.example.patient_app.service;

import com.example.patient_app.dto.PatientRequest;
import com.example.patient_app.entity.Patient;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface PatientService {

    Patient create(Patient patient);

    Patient update(Long id, Patient patient);

    void delete(Long id);

    Optional<Patient> findById(Long id);

    Page<Patient> search(
            Optional<Long> id,
            Optional<String>name,
            int page,
            int size,
            String sortBy,
            String direction);

}
