package com.example.springdatabasicdemo.infrastructure.repository;

import com.example.springdatabasicdemo.domain.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для работы с категориями товаров
 * Предоставляет CRUD операции и кастомные запросы
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    
    // Кастомные запросы, генерируемые Spring Data
    List<Category> findAllByName(String name);
    List<Category> findAllByDescriptionContaining(String word);
}

