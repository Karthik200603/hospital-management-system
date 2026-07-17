package com.hms.hospital_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hms.hospital_management_system.entity.LabTest;
import com.hms.hospital_management_system.service.LabTestService;

@RestController
@RequestMapping("/labtests")
public class LabTestController {

    @Autowired
    private LabTestService labTestService;

    // ================= SAVE =================

    @PostMapping
    public LabTest saveLabTest(@RequestBody LabTest labTest) {
        return labTestService.saveLabTest(labTest);
    }

    // ================= GET ALL =================

    @GetMapping
    public List<LabTest> getAllLabTests() {
        return labTestService.getAllLabTests();
    }

    // ================= GET BY ID =================

    @GetMapping("/{id}")
    public LabTest getLabTestById(@PathVariable Long id) {
        return labTestService.getLabTestById(id);
    }

    // ================= UPDATE =================

    @PutMapping("/{id}")
    public LabTest updateLabTest(
            @PathVariable Long id,
            @RequestBody LabTest labTest) {

        return labTestService.updateLabTest(id, labTest);
    }

    // ================= DELETE =================

    @DeleteMapping("/{id}")
    public String deleteLabTest(@PathVariable Long id) {

        labTestService.deleteLabTest(id);

        return "Lab Test Deleted Successfully";
    }

    // ================= SEARCH =================

    @GetMapping("/search")
    public List<LabTest> searchLabTests(
            @RequestParam String keyword) {

        return labTestService.searchLabTests(keyword);
    }
}