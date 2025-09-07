package com.example.springdatabasicdemo.infrastructure.repository;

import com.example.springdatabasicdemo.domain.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для работы с профилями клиентов
 * Предоставляет базовые CRUD операции
 */
@Repository
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Integer> {
    // Базовые CRUD операции наследуются от JpaRepository
}


