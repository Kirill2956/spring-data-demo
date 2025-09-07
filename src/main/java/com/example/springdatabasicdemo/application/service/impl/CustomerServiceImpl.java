package com.example.springdatabasicdemo.application.service.impl;

import com.example.springdatabasicdemo.application.service.CustomerService;
import com.example.springdatabasicdemo.domain.dto.CustomerDto;
import com.example.springdatabasicdemo.domain.entity.Customer;
import com.example.springdatabasicdemo.infrastructure.repository.CustomerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с клиентами
 * Содержит бизнес-логику для управления клиентами
 */
@Service
public class CustomerServiceImpl implements CustomerService<Integer> {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<CustomerDto> getAll() {
        return customerRepository.findAll().stream()
                .map((c) -> modelMapper.map(c, CustomerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDto register(CustomerDto customer) {
        Customer c = modelMapper.map(customer, Customer.class);
        return modelMapper.map(customerRepository.save(c), CustomerDto.class);
    }

    @Override
    public Optional<CustomerDto> findCustomer(Integer id) {
        return customerRepository.findById(id)
                .map(cust -> modelMapper.map(cust, CustomerDto.class));
    }

    @Override
    public void delete(Integer id) {
        customerRepository.deleteById(id);
    }

    @Override
    public CustomerDto updateCustomer(Integer id, CustomerDto customerDto) {
        Customer customerNew = modelMapper.map(customerDto, Customer.class);
        customerNew.setId(id);
        customerRepository.save(customerNew);
        return customerDto;
    }

    @Override
    public List<CustomerDto> findCustomerByName(String name) {
        return customerRepository.findAllByName(name).stream()
                .map((c) -> modelMapper.map(c, CustomerDto.class))
                .collect(Collectors.toList());
    }
}

