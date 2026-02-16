package com.example.hospital_management.controller;

import com.example.hospital_management.modules.Bill;
import com.example.hospital_management.modules.Patient;
import com.example.hospital_management.repository.Billrepo;
import com.example.hospital_management.service.Billservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/bill")
@RestController
public class Billcontroller {
    @Autowired
    Billservice billservice;
    @PostMapping("/create")
    public Bill create(@RequestBody Bill bill) {
        System.out.println("creating bill");
        return billservice.create(bill);


    }

    @GetMapping("/{id}")
    public Bill getbyId(@PathVariable Long id) {
        return billservice.getbyId(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        System.out.println("deleted");
        billservice.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id,@RequestBody Bill bill)
    {billservice.update(id,bill);

    }

    @GetMapping("/all")
    public List<Bill> get() {
        return billservice.get();


    }
}