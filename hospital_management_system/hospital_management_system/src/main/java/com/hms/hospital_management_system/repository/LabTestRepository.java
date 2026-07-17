package com.hms.hospital_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.hospital_management_system.entity.LabTest;

public interface LabTestRepository
        extends JpaRepository<LabTest, Long> {

    List<LabTest> findByPatient_FirstNameContainingIgnoreCase(String firstName);

}