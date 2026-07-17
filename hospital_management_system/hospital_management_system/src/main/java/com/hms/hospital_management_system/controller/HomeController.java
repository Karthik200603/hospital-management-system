package com.hms.hospital_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hms.hospital_management_system.repository.AppointmentRepository;
import com.hms.hospital_management_system.repository.BillingRepository;
import com.hms.hospital_management_system.repository.DoctorRepository;
import com.hms.hospital_management_system.repository.PatientRepository;

@Controller
public class HomeController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private BillingRepository billingRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/dashboard")
public String dashboard(Model model) {

    long patients = patientRepository.count();
    long doctors = doctorRepository.count();
    long appointments = appointmentRepository.count();
    long bills = billingRepository.count();

    model.addAttribute("patients", patients);
    model.addAttribute("doctors", doctors);
    model.addAttribute("appointments", appointments);
    model.addAttribute("bills", bills);
    model.addAttribute("revenue", billingRepository.getTotalRevenue());

    model.addAttribute(
            "recentAppointments",
            appointmentRepository.findTop5ByOrderByAppointmentIdDesc());

    // Chart Data
    model.addAttribute("patientCount", patients);
    model.addAttribute("doctorCount", doctors);
    model.addAttribute("appointmentCount", appointments);
    model.addAttribute("billCount", bills);

    return "dashboard";
}

    @GetMapping("/patients-page")
    public String patients() {
        return "patients";
    }

    @GetMapping("/doctors-page")
    public String doctors() {
        return "doctors";
    }

    @GetMapping("/appointments-page")
    public String appointments() {
        return "appointments";
    }
      @GetMapping("/medicine-page")
public String medicines() {
    return "medicine";
}
@GetMapping("/labtest-page")
public String labTests() {
    return "labtest";
}

    @GetMapping("/billing-page")
    public String billing() {
        return "billing";
    }
  
}