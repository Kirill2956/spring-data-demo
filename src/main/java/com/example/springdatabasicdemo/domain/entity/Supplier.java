package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "suppliers")
public class Supplier extends BaseEntity {
    
    private String name;
    private String contactPerson;
    private LocalDate contractDate;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "products_suppliers",
        joinColumns = @JoinColumn(name = "supplier_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private Set<Product> products = new HashSet<>();

    public Supplier(String name, String contactPerson, LocalDate contractDate) throws Exception {
        setName(name);
        setContactPerson(contactPerson);
        setContractDate(contractDate);
    }

    protected Supplier() {
    }

    @Column(name = "name", length = 100, nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "contact_person", length = 100, nullable = false)
    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    @Column(name = "contract_date", nullable = false)
    public LocalDate getContractDate() {
        return contractDate;
    }

    public void setContractDate(LocalDate contractDate) throws Exception {
        LocalDate minDate = LocalDate.of(1990, 1, 1);
        LocalDate maxDate = LocalDate.of(2030, 12, 31);
        
        if (contractDate.isBefore(minDate) || contractDate.isAfter(maxDate)) {
            throw new Exception("Contract date must be between 1990 and 2030");
        }
        this.contractDate = contractDate;
    }

    public Set<Product> getProducts() {
        return products;
    }

    public void setProducts(Set<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        this.products.add(product);
        // Упрощенная версия без bidirectional связи
    }

    public void removeProduct(Product product) {
        this.products.remove(product);
        // Упрощенная версия без bidirectional связи
    }

    @Override
    public String toString() {
        return String.format("Supplier{id=%d, name='%s', contactPerson='%s', contractDate=%s, productsCount=%d}", 
                id, name, contactPerson, contractDate, products != null ? products.size() : 0);
    }
}
