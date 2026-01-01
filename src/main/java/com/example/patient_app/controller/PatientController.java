package com.example.patient_app.controller;

import com.example.patient_app.dto.PatientRequest;
import com.example.patient_app.dto.PatientResponse;
import com.example.patient_app.entity.Patient;
import com.example.patient_app.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("api/patients")
public class PatientController {

    @Autowired private PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientResponse> create(@RequestBody PatientRequest patientRequest){
        Patient patientDto = fromPatientRequest(patientRequest);
        Patient newPatient = patientService.create(patientDto);
        return ResponseEntity.ok(toPatientResponse(newPatient));
    }

    @PutMapping("{id}")
    public ResponseEntity<PatientResponse> update(
            @PathVariable("id") Long id,
            @RequestBody Patient patientDto
    ) {
        Patient updatePatient = patientService.update(id, patientDto);
        return ResponseEntity.ok(toPatientResponse(updatePatient));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable("id")Long id) {
        patientService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("{id}")
    public ResponseEntity<PatientResponse> findById(@PathVariable("id")Long id) {
        Optional<Patient> optionalPatient = patientService.findById(id);

        if (!optionalPatient.isPresent()){
            return ResponseEntity.notFound().build();
        };
        return ResponseEntity.ok(toPatientResponse(optionalPatient.get()));
    }

    @GetMapping
    public ResponseEntity<Page<PatientResponse>> search(
            @RequestParam Optional<Long> pid,
            @RequestParam Optional<String> name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
            ){
        Page<Patient> result = patientService.search(
                pid, name, page, size, sortBy, direction
        );

        Page<PatientResponse> pageResponse = result.map(patient -> {
            PatientResponse r = new PatientResponse();
            r.setId(patient.getId());
            r.setFirstName(patient.getFirstName());
            r.setLastName(patient.getLastName());
            r.setDateOfBirth(patient.getDateOfBirth());
            r.setGender(patient.getGender());
            r.setPhone(patient.getPhone());
            r.setAddress(patient.getAddress());
            r.setSuburb(patient.getSuburb());
            r.setState(patient.getState());
            r.setPostCode(patient.getPostCode());
            return r;
        });
        return ResponseEntity.ok(pageResponse);
    }

    private Patient fromPatientRequest(PatientRequest req) {
        Patient p = new Patient();
        p.setId(req.getId());
        p.setAddress(req.getAddress());
        p.setFirstName(req.getFirstName());
        p.setLastName(req.getLastName());
        p.setDateOfBirth(req.getDateOfBirth());
        p.setGender(req.getGender());
        p.setPhone(req.getPhone());
        p.setPostCode(req.getPostCode());
        p.setState(req.getState());
        p.setSuburb(req.getSuburb());
        return p;
    }

    private PatientResponse toPatientResponse(Patient patient) {
        PatientResponse p = new PatientResponse();
        p.setId(patient.getId());
        p.setFirstName(patient.getFirstName());
        p.setLastName(patient.getLastName());
        p.setDateOfBirth(patient.getDateOfBirth());
        p.setGender(patient.getGender());
        p.setPhone(patient.getPhone());
        p.setAddress(patient.getAddress());
        p.setPostCode(patient.getPostCode());
        p.setState(patient.getState());
        p.setSuburb(patient.getSuburb());
        return p;
    }

}
