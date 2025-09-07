package com.example.springdatabasicdemo.application.service;

import com.example.springdatabasicdemo.domain.dto.SupplierDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Интерфейс сервиса для работы с поставщиками
 * Описывает бизнес-логику для управления поставщиками
 */
public interface SupplierService<ID> {
    
    // Базовые CRUD операции
    List<SupplierDto> getAll();
    Optional<SupplierDto> findSupplier(Integer id);
    SupplierDto register(SupplierDto supplier);
    void delete(ID id);
    SupplierDto updateSupplier(ID id, SupplierDto supplierDto);
    
    // Кастомные операции поиска
    List<SupplierDto> findSupplierByName(String name);
    List<SupplierDto> findSupplierByContactPerson(String contactPerson);
    List<SupplierDto> findSupplierByContractDateRange(LocalDate from, LocalDate until);
}


