package com.example.hospital_management.service;

import com.example.hospital_management.modules.Appointment;
import com.example.hospital_management.modules.Bill;
import com.example.hospital_management.modules.Doctor;
import com.example.hospital_management.repository.Appointmentrepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class Appointservice {
    @Autowired
    Appointmentrepo appointmentrepo;
    public List<Appointment> get() {

        System.out.println("into service layer");
        return appointmentrepo.findAll();
    }

    public Appointment create(Appointment appointment) {

        System.out.println("into service layer");
        return appointmentrepo.save(appointment);


    }

    public Appointment getbyId(Long id) {

        System.out.println("into service layer");
        Optional<Appointment> appointment = appointmentrepo.findById(id);
        return appointment.orElse(null);

    }

    public void delete(Long id) {

        System.out.println("deleted patient id");
        appointmentrepo.deleteById(id);


    }

    public Appointment update(Long id, Appointment updatea) {

        System.out.println("into service layer");
        Optional<Appointment> existing = appointmentrepo.findById(id);
        if (existing.isPresent()) {
            Appointment a = existing.get();
            a.setPatientId(updatea.getPatientId());
            a.setDocterId(updatea.getDocterId());
            a.setId(updatea.getId());
            a.setDate(updatea.getDate());
            return appointmentrepo.save(a);
        } else {
            log.error("something goone wromg");
            return null;
        }
    }



}
