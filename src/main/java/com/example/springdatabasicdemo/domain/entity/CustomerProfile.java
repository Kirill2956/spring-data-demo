package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_profiles")
public class CustomerProfile extends BaseEntity {
    
    private String email;
    private String password;
    private String phoneNumber;
    private String address;

    public CustomerProfile(String password, String email, String phoneNumber, String address) throws Exception {
        setEmail(email);
        setPassword(password);
        setPhoneNumber(phoneNumber);
        setAddress(address);
    }

    protected CustomerProfile() {
    }

    @Column(name = "email", length = 100, nullable = false, unique = true)
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Column(name = "password", length = 100, nullable = false)
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Column(name = "phone_number", length = 20, nullable = false)
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Column(name = "address", length = 200, nullable = true)
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return String.format("CustomerProfile{id=%d, email='%s', phoneNumber='%s', address='%s'}", 
                id, email, phoneNumber, address);
    }
}
