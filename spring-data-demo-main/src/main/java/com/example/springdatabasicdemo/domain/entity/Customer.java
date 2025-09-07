
package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
public class Customer extends BaseEntity {
    
    private String name;
    private LocalDate registrationDate;

    @OneToOne(optional = true)
    @JoinColumn(name = "profile_id", referencedColumnName = "id", nullable = true)
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private CustomerProfile profile;

    public Customer(String name, LocalDate registrationDate) throws Exception {
        setName(name);
        setRegistrationDate(registrationDate);
    }

    protected Customer() {
    }

    @Column(name = "name", length = 100, nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "registration_date", nullable = false)
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) throws Exception {
        LocalDate minDate = LocalDate.of(2020, 1, 1);
        LocalDate maxDate = LocalDate.of(2030, 12, 31);
        
        if (registrationDate.isBefore(minDate) || registrationDate.isAfter(maxDate)) {
            throw new Exception("Registration date must be between 2020 and 2030");
        }
        this.registrationDate = registrationDate;
    }

    public CustomerProfile getProfile() {
        return profile;
    }

    public void setProfile(CustomerProfile profile) {
        this.profile = profile;
    }

    @Override
    public String toString() {
        return String.format("Customer{id=%d, name='%s', registrationDate=%s, profile=%s}", 
                id, name, registrationDate, 
                profile != null ? profile.getEmail() : "null");
    }
}
