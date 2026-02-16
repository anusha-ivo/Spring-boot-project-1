package com.example.hospital_management.controller;

import com.example.hospital_management.modules.Appointment;
import com.example.hospital_management.modules.Patient;
import com.example.hospital_management.service.Appointservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/appoint")
@RestController
public class Appointmentcontroller {
    @Autowired
    Appointservice appointservice;
    @PostMapping("/create")
    public Appointment create(@RequestBody Appointment appointment) {
        System.out.println("creating appoint");
        return appointservice.create(appointment);

    }

    @GetMapping("/{id}")
    public Appointment getbyId(@PathVariable Long id) {
        return appointservice.getbyId(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        System.out.println("deleted");
        appointservice.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id,@RequestBody Appointment appointment) {
        appointservice.update(id,appointment);

    }

    @GetMapping("/all")
    public List<Appointment> get() {
        return appointservice.get();

    }
}
