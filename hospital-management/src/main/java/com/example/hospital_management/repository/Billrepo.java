package com.example.hospital_management.repository;

import com.example.hospital_management.modules.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Billrepo extends JpaRepository<Bill,Long> {


}
