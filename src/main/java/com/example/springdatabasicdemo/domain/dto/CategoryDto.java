package com.example.springdatabasicdemo.domain.dto;

/**
 * DTO для категории товаров
 * Содержит данные категории для передачи между слоями
 */
public class CategoryDto {
    public int id;
    public String name;
    public String description;

    // Конструкторы
    public CategoryDto(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public CategoryDto(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public CategoryDto() {}

    @Override
    public String toString() {
        return String.format("CategoryDto{id=%d, name='%s', description='%s'}", 
                id, name, description);
    }
}
