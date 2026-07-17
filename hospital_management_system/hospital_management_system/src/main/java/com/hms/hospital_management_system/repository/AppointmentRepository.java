package com.hms.hospital_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hms.hospital_management_system.entity.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatient_FirstNameContainingIgnoreCase(String firstName);

    // Latest appointments (highest ID first)
    List<Appointment> findTop5ByOrderByAppointmentIdDesc();

}