package com.example.hospital_management.service;

import com.example.hospital_management.modules.Doctor;
import com.example.hospital_management.modules.Patient;
import com.example.hospital_management.repository.Doctorrepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;
@Slf4j
@Service
public class Docterservice {
    @Autowired
    Doctorrepo doctorrepo;


    public List<Doctor> get() {

        System.out.println("into service layer");
        return doctorrepo.findAll();
    }

    public Doctor create(Doctor doctor) {

        System.out.println("into service layer");
        return doctorrepo.save(doctor);


    }

    public Doctor getbyId(Long id) {

        System.out.println("into service layer");
        Optional<Doctor> doctor = doctorrepo.findById(id);
        return doctor.orElse(null);

    }

    public void delete(Long id) {

        System.out.println("deleted patient id");
       doctorrepo.deleteById(id);


    }

    public Doctor update(Long id, Doctor updated) {

        System.out.println("into service layer");
        Optional<Doctor> existing = doctorrepo.findById(id);
        if (existing.isPresent()) {
            Doctor d = existing.get();
            d.setName(updated.getName());
            d.setAge(updated.getAge());

            d.setSpeciality(updated.getSpeciality());
            return doctorrepo.save(d);
        } else {
            log.error("something goone wromg");
            return null;
        }
    }
}
