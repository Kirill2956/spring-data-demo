package com.example.springdatabasicdemo.domain.dto;

/**
 * DTO для профиля клиента
 * Содержит данные профиля клиента для передачи между слоями
 * В toString скрыты конфиденциальные данные, оставлен только id
 */
public class CustomerProfileDto {
    public int id;
    public String email;
    public String password;
    public String phoneNumber;
    public String address;

    // Конструкторы
    public CustomerProfileDto(String email, String password, String phoneNumber, String address) {
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public CustomerProfileDto(int id, String email, String password, String phoneNumber, String address) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public CustomerProfileDto() {}

    @Override
    public String toString() {
        return String.format("CustomerProfileDto{id=%d}", id);
    }
}

