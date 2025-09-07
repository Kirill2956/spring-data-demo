package com.example.springdatabasicdemo.presentation.controller;

import com.example.springdatabasicdemo.application.service.CustomerService;
import com.example.springdatabasicdemo.domain.dto.CustomerDto;
import com.example.springdatabasicdemo.presentation.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService<Integer> customerService;

    @GetMapping("/customers")
    List<CustomerDto> all() {
        return customerService.getAll();
    }

    @PostMapping("/customers")
    CustomerDto newCustomer(@RequestBody CustomerDto customerDto) {
        return customerService.register(customerDto);
    }

    @GetMapping("/customers/{id}")
    CustomerDto one(@PathVariable Integer id) throws Throwable {
        return customerService.findCustomer(id)
                .orElseThrow(() -> new NotFoundException("Could not find customer " + id));
    }

    @DeleteMapping("/customers/{id}")
    void deleteCustomer(@PathVariable Integer id) throws Throwable {
        customerService.findCustomer(id)
                .orElseThrow(() -> new NotFoundException("Could not find customer " + id));
        customerService.delete(id);
    }

    @PostMapping("/customers/{id}")
    CustomerDto updateCustomer(@PathVariable Integer id, @RequestBody CustomerDto newCustomer) {
        return customerService.updateCustomer(id, newCustomer);
    }

    @GetMapping("/customers/names/{name}")
    List<CustomerDto> findCustomerByName(@PathVariable String name) {
        List<CustomerDto> customerDtos = customerService.findCustomerByName(name);
        if (customerDtos.isEmpty()) {
            throw new NotFoundException("Could not find customer " + name);
        }
        return customerDtos;
    }
}

