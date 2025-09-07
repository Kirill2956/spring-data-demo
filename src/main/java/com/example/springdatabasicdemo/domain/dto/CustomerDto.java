package com.example.springdatabasicdemo.domain.dto;

import java.time.LocalDate;

/**
 * DTO для клиента
 * Содержит данные клиента для передачи между слоями
 */
public class CustomerDto {
    public int id;
    public String name;
    public LocalDate registrationDate;

    public CustomerProfileDto profile;

    // Конструкторы
    public CustomerDto(String name, LocalDate registrationDate, CustomerProfileDto profile) {
        this.name = name;
        this.registrationDate = registrationDate;
        this.profile = profile;
    }

    public CustomerDto(int id, String name, LocalDate registrationDate, CustomerProfileDto profile) {
        this.id = id;
        this.name = name;
        this.registrationDate = registrationDate;
        this.profile = profile;
    }

    public CustomerDto() {}

    @Override
    public String toString() {
        return String.format("CustomerDto{id=%d, name='%s', registrationDate=%s, profile=%s}", 
                id, name, registrationDate, profile);
    }
}
