package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.entity.Doctor;
import com.hms.hospital_management_system.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor saveDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors(){
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id){
        return doctorRepository.findById(id).orElse(null);
    }

    public Doctor updateDoctor(Long id, Doctor doctor){

        Doctor existing = doctorRepository.findById(id).orElse(null);

        if(existing != null){

            existing.setDoctorName(doctor.getDoctorName());
            existing.setSpecialization(doctor.getSpecialization());
            existing.setPhone(doctor.getPhone());
            existing.setEmail(doctor.getEmail());
            existing.setExperience(doctor.getExperience());
            existing.setConsultationFee(doctor.getConsultationFee());

            return doctorRepository.save(existing);
        }

        return null;
    }

    public void deleteDoctor(Long id){
        doctorRepository.deleteById(id);
    }
    public List<Doctor> searchDoctors(String keyword) {

    if (keyword == null || keyword.trim().isEmpty()) {
        return doctorRepository.findAll();
    }

    return doctorRepository.findByDoctorNameContainingIgnoreCase(keyword);

}

}