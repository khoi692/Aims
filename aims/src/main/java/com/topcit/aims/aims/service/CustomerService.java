package com.topcit.aims.aims.service;

import com.topcit.aims.aims.dto.request.CustomerCreationRequest;
import com.topcit.aims.aims.dto.request.CustomerUpdateRequest;
import com.topcit.aims.aims.entity.Customer;
import com.topcit.aims.aims.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Customer createCustomer(CustomerCreationRequest request) {
        Customer customer = new Customer();
        customer.setFullName(request.getFullName());
        customer.setAddress(request.getAddress());
//        Mã hóa mật khẩu
        String encodePassword = passwordEncoder.encode(request.getPasswordHash());
        customer.setPasswordHash(encodePassword);
//        customer.setPasswordHash(request.getPasswordHash()); (chưa mã hóa)
        customer.setEmail(request.getEmail());
        customerRepository.save(customer);
        return customer;
    }

    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

    public Customer getCustomer(Integer id) {
        return customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer updateCustomer(Integer id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setFullName(request.getFullName());
        customer.setAddress(request.getAddress());
        customer.setEmail(request.getEmail());
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Integer id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customerRepository.delete(customer);
    }
}
