package com.example.springdatabasicdemo.presentation.controller;

import com.example.springdatabasicdemo.application.service.CustomerProfileService;
import com.example.springdatabasicdemo.domain.dto.CustomerProfileDto;
import com.example.springdatabasicdemo.presentation.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerProfileController {

    @Autowired
    private CustomerProfileService<Integer> customerProfileService;

    @GetMapping("/customer-profiles")
    List<CustomerProfileDto> all() {
        return customerProfileService.getAll();
    }

    @PostMapping("/customer-profiles")
    CustomerProfileDto newCustomerProfile(@RequestBody CustomerProfileDto customerProfileDto) {
        return customerProfileService.register(customerProfileDto);
    }

    @GetMapping("/customer-profiles/{id}")
    CustomerProfileDto one(@PathVariable Integer id) throws Throwable {
        return customerProfileService.findCustomerProfile(id)
                .orElseThrow(() -> new NotFoundException("Could not find customer profile " + id));
    }

    @DeleteMapping("/customer-profiles/{id}")
    void deleteCustomerProfile(@PathVariable Integer id) throws Throwable {
        customerProfileService.findCustomerProfile(id)
                .orElseThrow(() -> new NotFoundException("Could not find customer profile " + id));
        customerProfileService.delete(id);
    }

    @PostMapping("/customer-profiles/{id}")
    CustomerProfileDto updateCustomerProfile(@PathVariable Integer id, @RequestBody CustomerProfileDto newCustomerProfile) {
        return customerProfileService.updateCustomerProfile(id, newCustomerProfile);
    }
}

