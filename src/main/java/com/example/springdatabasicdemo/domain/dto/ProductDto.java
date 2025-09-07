package com.example.springdatabasicdemo.domain.dto;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class ProductDto {
    
    public int id;
    public String name;
    public String description;
    public BigDecimal price;
    public int stockQuantity;
    public double rating;
    public CategoryDto category;
    public Set<SupplierDto> suppliers = new HashSet<>();

    public ProductDto() {
    }

    public ProductDto(String name, String description, BigDecimal price, int stockQuantity, double rating) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.rating = rating;
    }

    public ProductDto(String name, String description, BigDecimal price, int stockQuantity, double rating, CategoryDto category) {
        this(name, description, price, stockQuantity, rating);
        this.category = category;
    }

    public ProductDto(String name, String description, BigDecimal price, int stockQuantity, double rating, CategoryDto category, Set<SupplierDto> suppliers) {
        this(name, description, price, stockQuantity, rating, category);
        this.suppliers = suppliers;
    }

    public ProductDto(int id, String name, String description, BigDecimal price, int stockQuantity, double rating, CategoryDto category, Set<SupplierDto> suppliers) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.rating = rating;
        this.category = category;
        this.suppliers = suppliers;
    }

    @Override
    public String toString() {
        return String.format("ProductDto{id=%d, name='%s', description='%s', price=%s, stockQuantity=%d, rating=%.1f, category=%s, suppliersCount=%d}", 
                id, name, description, price, stockQuantity, rating,
                category != null ? category.name : "null",
                suppliers != null ? suppliers.size() : 0);
    }
}