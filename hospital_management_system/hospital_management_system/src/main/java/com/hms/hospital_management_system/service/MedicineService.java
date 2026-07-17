package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.entity.Medicine;
import com.hms.hospital_management_system.repository.MedicineRepository;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    // ================= SAVE =================

    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    // ================= GET ALL =================

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    // ================= GET BY ID =================

    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id).orElse(null);
    }

    // ================= UPDATE =================

    public Medicine updateMedicine(Long id, Medicine medicine) {

        Medicine existing =
                medicineRepository.findById(id).orElse(null);

        if (existing != null) {

            existing.setMedicineName(medicine.getMedicineName());
            existing.setCategory(medicine.getCategory());
            existing.setManufacturer(medicine.getManufacturer());
            existing.setPrice(medicine.getPrice());
            existing.setStock(medicine.getStock());
            existing.setExpiryDate(medicine.getExpiryDate());

            return medicineRepository.save(existing);
        }

        return null;
    }

    // ================= DELETE =================

    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    // ================= SEARCH =================

    public List<Medicine> searchMedicine(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return medicineRepository.findAll();
        }

        return medicineRepository
                .findByMedicineNameContainingIgnoreCase(keyword);
    }

}