package com.example.hospital_management.controller;

import com.example.hospital_management.modules.Doctor;
import com.example.hospital_management.modules.Patient;
import com.example.hospital_management.service.Docterservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/doctor")
@RestController
public class Doctorcontroller {
    @Autowired
    Docterservice docterservice;
    @PostMapping("/create")
    public Doctor create(@RequestBody Doctor doctor){
        System.out.println("creating docter");
        return docterservice.create(doctor);

    }
    @GetMapping("/{id}")
    public Doctor getbyId(@PathVariable Long id){
        return docterservice.getbyId(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        System.out.println("deleted");
        docterservice.delete(id);
    }
    @PutMapping("/{id}")
    public void update(@PathVariable Long id,@RequestBody Doctor doctor){
        docterservice.update(id,doctor);

    }
    @GetMapping("/all")
    public List<Doctor> get(){
        return docterservice.get();

}
}