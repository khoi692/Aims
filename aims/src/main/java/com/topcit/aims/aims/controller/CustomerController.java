package com.topcit.aims.aims.controller;

import com.topcit.aims.aims.dto.request.CustomerCreationRequest;
import com.topcit.aims.aims.dto.request.CustomerUpdateRequest;
import com.topcit.aims.aims.entity.Customer;
import com.topcit.aims.aims.repository.CustomerRepository;
import com.topcit.aims.aims.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @PostMapping("/customers")
    public Customer createCustomer(@RequestBody CustomerCreationRequest request){
        return customerService.createCustomer(request);
    }

    @GetMapping("/customers")
    public List<Customer> getAllCustomer(){
        return customerService.getAllCustomer();
    }

    @GetMapping("customers/{id}")
    public Customer getCustomerById(@PathVariable Integer id) {
        return customerService.getCustomer(id);
    }

    @PutMapping("/customers/{id}")
    public Customer updateCustomer(@RequestBody CustomerUpdateRequest request, @PathVariable Integer id) {
        return customerService.updateCustomer(id, request);
    }

    @DeleteMapping("/customers/{id}")
    public String deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
        return "Customer with id " + id + " has been deleted successfully.";
    }
}
