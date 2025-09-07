package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.HashSet;
import java.util.Set;

/**
 * Сущность Категория товаров
 * Представляет категорию товаров в системе магазина
 */
@Entity
@Table(name = "categories")
public class Category extends BaseEntity {
    
    private String name;
    private String description;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "category")
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private Set<Product> products;

    // Конструкторы
    public Category(String name, String description) {
        setName(name);
        setDescription(description);
        products = new HashSet<>();
    }

    public Category() {
        this.products = new HashSet<>();
    }

    // Геттеры и сеттеры
    @Column(name = "name", length = 50, nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "description", length = 200, nullable = false)
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Product> getProducts() {
        return products;
    }

    public void setProducts(Set<Product> products) {
        this.products = products;
    }

    // Методы для работы с товарами
    public void addProduct(Product product) {
        this.products.add(product);
        product.setCategory(this);
    }

    public void removeProduct(Product product) {
        this.products.remove(product);
        product.setCategory(null);
    }

    @Override
    public String toString() {
        return String.format("Category{id=%d, name='%s', description='%s', productsCount=%d}", 
                id, name, description, products != null ? products.size() : 0);
    }
}
