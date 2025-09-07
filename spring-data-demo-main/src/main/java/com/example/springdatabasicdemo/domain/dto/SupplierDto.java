package com.example.springdatabasicdemo.domain.dto;

import java.time.LocalDate;

/**
 * DTO для поставщика
 * Содержит данные поставщика для передачи между слоями
 */
public class SupplierDto {
    public int id;
    public String name;
    public String contactPerson;
    public LocalDate contractDate;

    // Конструкторы
    public SupplierDto(String name, String contactPerson, LocalDate contractDate) {
        this.name = name;
        this.contactPerson = contactPerson;
        this.contractDate = contractDate;
    }

    public SupplierDto(int id, String name, String contactPerson, LocalDate contractDate) {
        this.id = id;
        this.name = name;
        this.contactPerson = contactPerson;
        this.contractDate = contractDate;
    }

    public SupplierDto() {}

    @Override
    public String toString() {
        return String.format("SupplierDto{id=%d, name='%s', contactPerson='%s', contractDate=%s}", 
                id, name, contactPerson, contractDate);
    }
}

