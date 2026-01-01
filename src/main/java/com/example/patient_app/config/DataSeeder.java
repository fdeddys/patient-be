package com.example.patient_app.config;

import com.example.patient_app.entity.Patient;
import com.example.patient_app.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired private PatientRepository repository;
    @Override
    public void run(String... args) throws Exception {
        Patient p1 = new Patient();
        p1.setFirstName("tes1");
        p1.setLastName("name 1");
        p1.setDateOfBirth(LocalDate.of(2000, 1, 1));
        p1.setGender("Male");
        p1.setPhone("0812345678");
        p1.setAddress("address 1");
        p1.setSuburb("suburb 1");
        p1.setState("state 1");
        p1.setPostCode("11111");
        repository.save(p1);

        Patient p2 = new Patient();
        p2.setFirstName("Tes2");
        p2.setLastName("name 2");
        p2.setDateOfBirth(LocalDate.of(2000, 1, 1));
        p2.setGender("Female");
        p2.setPhone("08552212123");
        p2.setAddress("address 2");
        p2.setSuburb("suburb 2");
        p2.setState("state 2");
        p2.setPostCode("222");
        repository.save(p2);
    }
}
