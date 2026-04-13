package com.example.landingpage_demo.Service.Impl;

import com.example.landingpage_demo.Service.CustomerService;
import com.example.landingpage_demo.dto.CustomerDTO;
import com.example.landingpage_demo.entity.Customer;
import com.example.landingpage_demo.repositories.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepo customerRepo;
    @Override
    public Customer convertDTO2Entity(CustomerDTO customerDTO, Customer customer) {
        return null;
    }

    @Override
    public CustomerDTO convertEntity2DTO(Customer customer, CustomerDTO customerDTO) {
        return null;
    }

    @Override
    public Optional<Customer> findByPhoneNumber(String phoneNumber) {
        return customerRepo.findByPhoneNumber(phoneNumber);
    }

    @Override
    public Customer save(Customer customer) {
        return customerRepo.save(customer);    }

    @Override
    public Customer findOrCreate(String fullName, String phoneNumber, String address) {
        return null;
    }
}
