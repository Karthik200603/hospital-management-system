package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.entity.LabTest;
import com.hms.hospital_management_system.repository.LabTestRepository;

@Service
public class LabTestService {

    @Autowired
    private LabTestRepository labTestRepository;

    // ================= SAVE =================

    public LabTest saveLabTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    // ================= GET ALL =================

    public List<LabTest> getAllLabTests() {
        return labTestRepository.findAll();
    }

    // ================= GET BY ID =================

    public LabTest getLabTestById(Long id) {
        return labTestRepository.findById(id).orElse(null);
    }

    // ================= UPDATE =================

    public LabTest updateLabTest(Long id, LabTest labTest) {

        LabTest existing =
                labTestRepository.findById(id).orElse(null);

        if (existing != null) {

            existing.setPatient(labTest.getPatient());
            existing.setTestName(labTest.getTestName());
            existing.setTestDate(labTest.getTestDate());
            existing.setResult(labTest.getResult());
            existing.setStatus(labTest.getStatus());

            return labTestRepository.save(existing);
        }

        return null;
    }

    // ================= DELETE =================

    public void deleteLabTest(Long id) {
        labTestRepository.deleteById(id);
    }

    // ================= SEARCH =================

    public List<LabTest> searchLabTests(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return labTestRepository.findAll();
        }

        return labTestRepository
                .findByPatient_FirstNameContainingIgnoreCase(keyword);
    }

}