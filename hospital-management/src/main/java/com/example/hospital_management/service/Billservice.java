package com.example.hospital_management.service;

import com.example.hospital_management.modules.Bill;
import com.example.hospital_management.modules.Doctor;
import com.example.hospital_management.repository.Billrepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Slf4j
@Service
public class Billservice {
    @Autowired
    Billrepo billrepo;
    public List<Bill> get() {

        System.out.println("into service layer");
        return billrepo.findAll();
    }

    public Bill create(Bill bill) {

        System.out.println("into service layer");
        return billrepo.save(bill);


    }

    public Bill getbyId(Long id) {

        System.out.println("into service layer");
        Optional<Bill> bill = billrepo.findById(id);
        return bill.orElse(null);

    }

    public void delete(Long id) {

        System.out.println("deleted patient id");
        billrepo.deleteById(id);


    }

    public Bill update(Long id, Bill updateb) {

        System.out.println("into service layer");
        Optional<Bill> existing = billrepo.findById(id);
        if (existing.isPresent()) {
           Bill b = existing.get();

            b.setPatientId(updateb.getPatientId());
            b.setDocterId(updateb.getDocterId());

            b.setDate(updateb.getDate());
            return billrepo.save(b);
        } else {
            log.error("something goone wromg");
            return null;
        }
    }
}
