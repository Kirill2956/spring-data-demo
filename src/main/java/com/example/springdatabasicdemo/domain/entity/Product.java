package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    private String name;
    private String description;

    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id", referencedColumnName = "id", nullable = false)
    private Category category;

    public Product() {
    }

    public Product(String name, String description) throws Exception {
        setName(name);
        setDescription(description);
    }

    public Product(String name, String description, Category category) throws Exception {
        this(name, description);
        setCategory(category);
    }

    @Column(name = "name", length = 150, nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "description", length = 500, nullable = true)
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product { id=" + id + ", name=" + name + ", description=" + description + ", category=" + category + " }";
    }
}
