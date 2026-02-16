package com.example.hospital_management.repository;

import com.example.hospital_management.modules.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Patientrepository  extends JpaRepository<Patient,Long> {

}
