package com.crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.crm.model.Customer;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import org.springframework.data.domain.Page;      // ✅
import org.springframework.data.domain.Pageable; // ✅

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    @Query("SELECT c FROM Customer c WHERE " +
            "LOWER(c.customerName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(c.customerEmail) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "c.customerPhone LIKE CONCAT('%', :keyword, '%')")
    List<Customer> searchCustomers(@Param("keyword") String keyword);

    @Query("SELECT c FROM Customer c WHERE " +
            "(:keyword IS NULL OR LOWER(c.customerName) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
            "(:education IS NULL OR c.customerEducation = :education) AND " +
            "(:designation IS NULL OR c.customerDesignation = :designation)")
    Page<Customer> searchCustomers(String keyword, String education, String designation, Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE " +
            "(:keyword IS NULL OR LOWER(c.customerName) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
            "(:educationId IS NULL OR c.customerEducation.id = :educationId) AND " +
            "(:designationId IS NULL OR c.customerDesignation.id = :designationId)")
    Page<Customer> searchCustomers(String keyword,
                                   Long educationId,
                                   Long designationId,
                                   Pageable pageable);
}