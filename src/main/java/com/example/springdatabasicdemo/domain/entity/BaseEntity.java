package com.example.springdatabasicdemo.domain.entity;

import jakarta.persistence.*;

/**
 * Базовая сущность для всех доменных объектов
 * Содержит общие поля и аннотации
 */
@MappedSuperclass
public class BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    protected Integer id;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
