package com.example.springdatabasicdemo.application.service;

import com.example.springdatabasicdemo.domain.dto.CustomerDto;

import java.util.List;
import java.util.Optional;

/**
 * Интерфейс сервиса для работы с клиентами
 * Описывает бизнес-логику для управления клиентами
 */
public interface CustomerService<ID> {
    
    // Базовые CRUD операции
    List<CustomerDto> getAll();
    CustomerDto register(CustomerDto customer);
    Optional<CustomerDto> findCustomer(Integer id);
    void delete(ID id);
    CustomerDto updateCustomer(ID id, CustomerDto customerDto);
    
    // Кастомные операции поиска
    List<CustomerDto> findCustomerByName(String name);
}

