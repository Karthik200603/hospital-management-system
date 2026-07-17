package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.entity.Appointment;
import com.hms.hospital_management_system.entity.Doctor;
import com.hms.hospital_management_system.entity.Patient;
import com.hms.hospital_management_system.repository.AppointmentRepository;
import com.hms.hospital_management_system.repository.DoctorRepository;
import com.hms.hospital_management_system.repository.PatientRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    // ================= SAVE =================

    public Appointment saveAppointment(Appointment appointment) {

        Patient patient = patientRepository
                .findById(appointment.getPatient().getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository
                .findById(appointment.getDoctor().getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appointmentRepository.save(appointment);
    }

    // ================= GET ALL =================

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // ================= GET BY ID =================

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    // ================= UPDATE =================

    public Appointment updateAppointment(Long id, Appointment appointment) {

        Appointment existing =
                appointmentRepository.findById(id).orElse(null);

        if (existing != null) {

            Patient patient = patientRepository
                    .findById(appointment.getPatient().getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient not found"));

            Doctor doctor = doctorRepository
                    .findById(appointment.getDoctor().getDoctorId())
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));

            existing.setPatient(patient);
            existing.setDoctor(doctor);
            existing.setAppointmentDate(appointment.getAppointmentDate());
            existing.setAppointmentTime(appointment.getAppointmentTime());
            existing.setStatus(appointment.getStatus());

            return appointmentRepository.save(existing);
        }

        return null;
    }

    // ================= DELETE =================

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    // ================= SEARCH =================

    public List<Appointment> searchAppointments(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return appointmentRepository.findAll();
        }

        return appointmentRepository
                .findByPatient_FirstNameContainingIgnoreCase(keyword);
    }
}