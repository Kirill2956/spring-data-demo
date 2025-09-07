package com.example.springdatabasicdemo.domain.dto;

import java.math.BigDecimal;
import java.util.Set;

public class ProductDto {
    
    public int id;
    public String name;
    public String description;
    public BigDecimal price;
    public int quantity;
    public double rating;
    public CategoryDto category;
    public Set<SupplierDto> suppliers;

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

    public ProductDto(String name, String description, BigDecimal price, int quantity, double rating, CategoryDto category, Set<SupplierDto> suppliers) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.rating = rating;
        this.category = category;
        this.suppliers = suppliers;
    }

    public ProductDto(int id, String name, String description, BigDecimal price, int quantity, double rating, CategoryDto category, Set<SupplierDto> suppliers) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.rating = rating;
        this.category = category;
        this.suppliers = suppliers;
    }

    @Override
    public String toString() {
        return String.format("ProductDto{id=%d, name='%s', description='%s', price=%s, quantity=%d, rating=%.1f, category=%s, suppliers=%d}", 
                id, name, description, price, quantity, rating,
                category != null ? category.name : "null",
                suppliers != null ? suppliers.size() : 0);
    }
}