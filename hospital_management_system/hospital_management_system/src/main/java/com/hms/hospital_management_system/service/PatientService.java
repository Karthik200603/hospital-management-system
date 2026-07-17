package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.entity.Patient;
import com.hms.hospital_management_system.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // Save Patient
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Get All Patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Get Patient By ID
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    // Search Patient by First Name
    public List<Patient> searchPatients(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return patientRepository.findAll();
        }

        return patientRepository.findByFirstNameContainingIgnoreCase(keyword);
    }

    // Update Patient
    public Patient updatePatient(Long id, Patient patient) {

        Patient existing = patientRepository.findById(id).orElse(null);

        if (existing != null) {

            existing.setFirstName(patient.getFirstName());
            existing.setLastName(patient.getLastName());
            existing.setAge(patient.getAge());
            existing.setGender(patient.getGender());
            existing.setPhone(patient.getPhone());
            existing.setEmail(patient.getEmail());
            existing.setAddress(patient.getAddress());
            existing.setBloodGroup(patient.getBloodGroup());
            existing.setDisease(patient.getDisease());

            return patientRepository.save(existing);
        }

        return null;
    }

    // Delete Patient
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

}