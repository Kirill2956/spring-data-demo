package com.example.springdatabasicdemo.domain.dto;

public class ProductDto {
    
    public int id;
    public String name;
    public String description;
    public CategoryDto category;

    public ProductDto() {
    }

    public ProductDto(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public ProductDto(String name, String description, CategoryDto category) {
        this(name, description);
        this.category = category;
    }

    public ProductDto(int id, String name, String description, CategoryDto category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("ProductDto{id=%d, name='%s', description='%s', category=%s}", 
                id, name, description,
                category != null ? category.name : "null");
    }
}