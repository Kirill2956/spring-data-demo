package com.example.springdatabasicdemo.infrastructure.repository;

import com.example.springdatabasicdemo.domain.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Репозиторий для работы с поставщиками
 * Предоставляет CRUD операции и кастомные запросы
 */
@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
    
    // Кастомные запросы, генерируемые Spring Data
    List<Supplier> findAllByName(String name);
    List<Supplier> findAllByContactPerson(String contactPerson);
    List<Supplier> findAllByContractDateBetween(LocalDate from, LocalDate until);
}

