package com.example.hospital_management.controller;

import com.example.hospital_management.modules.Patient;
import com.example.hospital_management.service.Patientservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("patient")
public class Patientcontroller {
    @Autowired
    Patientservice patientservice;
    @PostMapping("/create")
    public Patient create(@RequestBody Patient patient){
        System.out.println("creating patient");
        return patientservice.create(patient);

    }
    @GetMapping("/{id}")
    public Patient getbyId(@PathVariable Long id){
        return patientservice.getbyId(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        System.out.println("deleted");
        patientservice.delete(id);
    }
    @PutMapping("/{id}")
    public void update(@PathVariable Long id,@RequestBody Patient patient)
    {
        patientservice.update(id,patient);

    }
    @GetMapping("/all")
    public List<Patient> get(){
        return patientservice.get();

    }



}
