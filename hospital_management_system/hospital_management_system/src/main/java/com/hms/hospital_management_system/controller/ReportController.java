package com.hms.hospital_management_system.controller;

import java.io.ByteArrayInputStream;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hms.hospital_management_system.repository.AppointmentRepository;
import com.hms.hospital_management_system.repository.BillingRepository;
import com.hms.hospital_management_system.repository.DoctorRepository;
import com.hms.hospital_management_system.repository.PatientRepository;
import com.hms.hospital_management_system.service.ExcelReportService;
import com.hms.hospital_management_system.service.PdfReportService;

@Controller
public class ReportController {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillingRepository billingRepository;

    private final PdfReportService pdfReportService;
    private final ExcelReportService excelReportService;

    public ReportController(
            PatientRepository patientRepository,
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository,
            BillingRepository billingRepository,
            PdfReportService pdfReportService,
            ExcelReportService excelReportService) {

        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
        this.billingRepository = billingRepository;
        this.pdfReportService = pdfReportService;
        this.excelReportService = excelReportService;
    }

    @GetMapping("/reports")
    public String reports(Model model) {

        model.addAttribute("totalPatients", patientRepository.count());
        model.addAttribute("totalDoctors", doctorRepository.count());
        model.addAttribute("totalAppointments", appointmentRepository.count());
        model.addAttribute("totalBills", billingRepository.count());
        model.addAttribute("revenue", billingRepository.getTotalRevenue());

        return "reports";
    }

    @GetMapping("/reports/pdf")
    public ResponseEntity<InputStreamResource> downloadPdf() {

        ByteArrayInputStream pdf = pdfReportService.generatePdf(

                patientRepository.count(),
                doctorRepository.count(),
                appointmentRepository.count(),
                billingRepository.count(),
                billingRepository.getTotalRevenue());

        HttpHeaders headers = new HttpHeaders();

        headers.add(
                "Content-Disposition",
                "attachment; filename=Hospital_Report.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdf));
    }

    @GetMapping("/reports/excel")
    public ResponseEntity<InputStreamResource> downloadExcel() {

        ByteArrayInputStream excel = excelReportService.generateExcel(

                patientRepository.count(),
                doctorRepository.count(),
                appointmentRepository.count(),
                billingRepository.count(),
                billingRepository.getTotalRevenue());

        HttpHeaders headers = new HttpHeaders();

        headers.add(
                "Content-Disposition",
                "attachment; filename=Hospital_Report.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(excel));
    }
}