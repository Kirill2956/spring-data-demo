package com.example.springdatabasicdemo.application.service.impl;

import com.example.springdatabasicdemo.application.service.CustomerProfileService;
import com.example.springdatabasicdemo.domain.dto.CustomerProfileDto;
import com.example.springdatabasicdemo.domain.entity.CustomerProfile;
import com.example.springdatabasicdemo.infrastructure.repository.CustomerProfileRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с профилями клиентов
 * Содержит бизнес-логику для управления профилями клиентов
 */
@Service
public class CustomerProfileServiceImpl implements CustomerProfileService<Integer> {
    
    @Autowired
    private CustomerProfileRepository customerProfileRepository;
    
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<CustomerProfileDto> getAll() {
        return customerProfileRepository.findAll().stream()
                .map((cp) -> modelMapper.map(cp, CustomerProfileDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public CustomerProfileDto register(CustomerProfileDto customerProfile) {
        CustomerProfile cp = modelMapper.map(customerProfile, CustomerProfile.class);
        return modelMapper.map(customerProfileRepository.save(cp), CustomerProfileDto.class);
    }

    @Override
    public Optional<CustomerProfileDto> findCustomerProfile(Integer id) {
        return customerProfileRepository.findById(id)
                .map(cp -> modelMapper.map(cp, CustomerProfileDto.class));
    }

    @Override
    public void delete(Integer id) {
        customerProfileRepository.deleteById(id);
    }

    @Override
    public CustomerProfileDto updateCustomerProfile(Integer id, CustomerProfileDto customerProfileDto) {
        CustomerProfile customerProfileNew = modelMapper.map(customerProfileDto, CustomerProfile.class);
        customerProfileNew.setId(id);
        customerProfileRepository.save(customerProfileNew);
        return customerProfileDto;
    }
}

