package com.example.hospital_management.repository;

import com.example.hospital_management.modules.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Doctorrepo  extends JpaRepository<Doctor,Long> {
}
