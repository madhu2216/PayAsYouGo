package com.example.PAYG.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PAYG.Model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
    
}
