package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
    private double rating;

    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id", referencedColumnName = "id", nullable = false)
    private Category category;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "products_suppliers",
        joinColumns = @JoinColumn(name = "product_id"),
        inverseJoinColumns = @JoinColumn(name = "supplier_id")
    )
    private Set<Supplier> suppliers = new HashSet<>();

    public Product() {
    }

    public Product(String name, String description) throws Exception {
        setName(name);
        setDescription(description);
        this.price = BigDecimal.ZERO;
        this.quantity = 0;
        this.rating = 0.0;
    }

    public Product(String name, String description, Category category) throws Exception {
        this(name, description);
        setCategory(category);
    }

    public Product(String name, String description, BigDecimal price, int quantity, double rating, Category category, Set<Supplier> suppliers) throws Exception {
        setName(name);
        setDescription(description);
        setPrice(price);
        setQuantity(quantity);
        setRating(rating);
        setCategory(category);
        setSuppliers(suppliers);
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

    @Column(name = "price", precision = 10, scale = 2, nullable = false)
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Column(name = "quantity", nullable = false)
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Column(name = "rating", precision = 3, scale = 1, nullable = false)
    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public Set<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(Set<Supplier> suppliers) {
        this.suppliers = suppliers;
    }

    public void addSupplier(Supplier supplier) {
        this.suppliers.add(supplier);
        supplier.getProducts().add(this);
    }

    public void removeSupplier(Supplier supplier) {
        this.suppliers.remove(supplier);
        supplier.getProducts().remove(this);
    }

    @Override
    public String toString() {
        return "Product { id=" + id + ", name=" + name + ", description=" + description + ", price=" + price + 
               ", quantity=" + quantity + ", rating=" + rating + ", category=" + category + ", suppliers=" + suppliers.size() + " }";
    }
}
