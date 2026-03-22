package com.example.PAYG.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.PAYG.Model.Payment;

public interface PaymentRepositry extends JpaRepository<Payment, Long>{


    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.customer.id = :customerId")
    Double getTotalPaid(Long customerId);

    Page<Payment> findByCustomerId(Long customerId, Pageable pageable);

    
}
