package com.hms.hospital_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hms.hospital_management_system.entity.Bill;

public interface BillingRepository extends JpaRepository<Bill, Long> {

    @Query("SELECT COALESCE(SUM(b.amount), 0) FROM Bill b")
    Double getTotalRevenue();

}