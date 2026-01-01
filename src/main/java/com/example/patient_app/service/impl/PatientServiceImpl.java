package com.example.patient_app.service.impl;

import com.example.patient_app.dto.PatientRequest;
import com.example.patient_app.dto.PatientResponse;
import com.example.patient_app.entity.Patient;
import com.example.patient_app.repository.PatientRepository;
import com.example.patient_app.service.PatientService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository repository;

    @Override
    public Patient create(Patient patient) {
        patient.setId(null);
        return repository.save(patient);
    }

    @Override
    public Patient update(Long id, Patient patient) {
        Patient currentPatient = repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Patient not found !")
                );

        currentPatient.setFirstName(patient.getFirstName());
        currentPatient.setLastName(patient.getLastName());
        currentPatient.setDateOfBirth(patient.getDateOfBirth());
        currentPatient.setGender(patient.getGender());
        currentPatient.setPhone(patient.getPhone());
        currentPatient.setAddress(patient.getAddress());
        currentPatient.setSuburb(patient.getSuburb());
        currentPatient.setState(patient.getState());
        currentPatient.setPostCode(patient.getPostCode());
        return repository.save(currentPatient);
    };

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Patient> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Page<Patient> search(Optional<Long> pid, Optional<String> name, int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Patient> spec = (root, query, cb) -> cb.conjunction();
        if (pid.isPresent()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("id"), pid.get()));
        }

        if (name.isPresent() && !name.get().isBlank()) {
            String nameCriteria = name.get().trim().toLowerCase();
            spec = spec.and((root, query, cb) -> cb.or(
                    cb.like(cb.lower(root.get("firstName")), "%" + nameCriteria + "%"),
                    cb.like(cb.lower(root.get("lastName")), "%" + nameCriteria + "%")
            ));
        }

        return repository.findAll(spec, pageable);
    }
}
