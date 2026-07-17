package com.hms.hospital_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.hospital_management_system.entity.Bill;
import com.hms.hospital_management_system.repository.BillingRepository;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    public Bill saveBill(Bill bill) {
        return billingRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billingRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billingRepository.findById(id).orElse(null);
    }

    public void deleteBill(Long id) {
        billingRepository.deleteById(id);
    }
}