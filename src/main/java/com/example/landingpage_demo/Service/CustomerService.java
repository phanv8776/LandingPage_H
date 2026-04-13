package com.example.landingpage_demo.Service;

import com.example.landingpage_demo.dto.CustomerDTO;
import com.example.landingpage_demo.entity.Customer;
import jakarta.persistence.Entity;
import org.springframework.stereotype.Service;

import java.util.Optional;

public interface CustomerService {
        Customer convertDTO2Entity(CustomerDTO customerDTO, Customer customer);
        CustomerDTO convertEntity2DTO(Customer customer, CustomerDTO customerDTO);
        Optional<Customer> findByPhoneNumber(String phoneNumber);
        Customer save(Customer customer); // Để lưu khách hàng mới
        // Có thể thêm phương thức tìm hoặc tạo mới để dùng trong Order
        Customer findOrCreate(String fullName, String phoneNumber, String address);

}
