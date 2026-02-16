package com.example.hospital_management.service;

import com.example.hospital_management.modules.Patient;
import com.example.hospital_management.repository.Patientrepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class Patientservice {
    @Autowired
    Patientrepository patientrepository;

    public List<Patient> get() {

        System.out.println("into service layer");
        return patientrepository.findAll();
    }

    public Patient create(Patient patient) {

        System.out.println("into service layer");
        return patientrepository.save(patient);


    }

    public Patient getbyId(Long id) {

        System.out.println("into service layer");
        Optional<Patient> patient = patientrepository.findById(id);
        return patient.orElse(null);

    }

    public void delete(Long id) {

        System.out.println("deleted patient id");
        patientrepository.deleteById(id);


    }

    public Patient update(Long id, Patient updatep) {

        System.out.println("into service layer");
        Optional<Patient> existing = patientrepository.findById(id);
        if (existing.isPresent()) {
            Patient p = existing.get();
            p.setName(updatep.getName());
            p.setAge(updatep.getAge());
            p.setGender(updatep.getGender());
             return patientrepository.save(p);
        } else {
            log.error("something goone wromg");
            return null;
        }
    }
}




