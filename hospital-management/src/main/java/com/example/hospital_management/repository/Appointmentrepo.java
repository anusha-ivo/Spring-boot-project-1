package com.example.hospital_management.repository;

import com.example.hospital_management.modules.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Appointmentrepo extends JpaRepository<Appointment,Long> {

}
