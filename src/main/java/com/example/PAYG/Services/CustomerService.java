package com.example.PAYG.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PAYG.Model.Customer;
import com.example.PAYG.Repository.CustomerRepository;

@Service
public class CustomerService {
    
    @Autowired 
    private CustomerRepository customerRepository;

    public Customer create(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id).get();
    }
}
