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
    private BigDecimal price;
    private int stockQuantity;
    private double rating;

    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id", referencedColumnName = "id", nullable = false)
    private Category category;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "products_suppliers",
        joinColumns = @JoinColumn(name = "product_id"),
        inverseJoinColumns = @JoinColumn(name = "supplier_id")
    )
    private Set<Supplier> suppliers = new HashSet<>();

    public Product() {
    }

    public Product(String name, String description, BigDecimal price, int stockQuantity, double rating) throws Exception {
        setName(name);
        setDescription(description);
        setPrice(price);
        setStockQuantity(stockQuantity);
        setRating(rating);
    }

    public Product(String name, String description, BigDecimal price, int stockQuantity, double rating, Category category) throws Exception {
        this(name, description, price, stockQuantity, rating);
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

    @Column(name = "price", nullable = false)
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Column(name = "stock_quantity", nullable = false)
    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @Column(name = "rating", nullable = false)
    public double getRating() {
        return rating;
    }

    public void setRating(double rating) throws Exception {
        if (rating <= 0 || rating >= 10) {
            throw new Exception("Rating must be between 0 and 10");
        }
        this.rating = rating;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Set<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(Set<Supplier> suppliers) {
        this.suppliers = suppliers;
    }

    public void addSupplier(Supplier supplier) {
        this.suppliers.add(supplier);
        if (supplier.getProducts() != null) {
            supplier.getProducts().add(this);
        }
    }

    public void removeSupplier(Supplier supplier) {
        this.suppliers.remove(supplier);
        if (supplier.getProducts() != null) {
            supplier.getProducts().remove(this);
        }
    }

    @Override
    public String toString() {
        return "Product { id=" + id + ", name=" + name + ", description=" + description + ", price=" + price + ", stockQuantity=" + stockQuantity + ", rating=" + rating + ", category=" + category + ", suppliers=" + suppliers + " }";
    }
}
