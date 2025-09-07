package com.example.springdatabasicdemo.infrastructure.repository;

import com.example.springdatabasicdemo.domain.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для работы с клиентами
 * Предоставляет CRUD операции и кастомные запросы
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    
    // Кастомные запросы, генерируемые Spring Data
    List<Customer> findAllByName(String name);
}

