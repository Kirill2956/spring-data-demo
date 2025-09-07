package com.example.springdatabasicdemo.application.service;

import com.example.springdatabasicdemo.domain.dto.CategoryDto;

import java.util.List;
import java.util.Optional;

/**
 * Интерфейс сервиса для работы с категориями товаров
 * Описывает бизнес-логику для управления категориями
 */
public interface CategoryService<ID> {
    
    // Базовые CRUD операции
    List<CategoryDto> getAll();
    CategoryDto register(CategoryDto category);
    Optional<CategoryDto> findCategory(Integer id);
    void delete(ID id);
    CategoryDto updateCategory(ID id, CategoryDto categoryDto);
    
    // Кастомные операции поиска
    List<CategoryDto> findCategoryByName(String name);
    List<CategoryDto> findCategoryByWordInDescription(String word);
}

