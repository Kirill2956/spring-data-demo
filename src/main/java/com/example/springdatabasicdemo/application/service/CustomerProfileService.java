package com.example.springdatabasicdemo.application.service;

import com.example.springdatabasicdemo.domain.dto.CustomerProfileDto;

import java.util.List;
import java.util.Optional;

/**
 * Интерфейс сервиса для работы с профилями клиентов
 * Описывает бизнес-логику для управления профилями клиентов
 */
public interface CustomerProfileService<ID> {
    
    // Базовые CRUD операции
    List<CustomerProfileDto> getAll();
    CustomerProfileDto register(CustomerProfileDto customerProfile);
    Optional<CustomerProfileDto> findCustomerProfile(Integer id);
    void delete(ID id);
    CustomerProfileDto updateCustomerProfile(ID id, CustomerProfileDto customerProfileDto);
}

