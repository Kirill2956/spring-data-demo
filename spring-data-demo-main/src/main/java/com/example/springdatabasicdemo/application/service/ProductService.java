package com.example.springdatabasicdemo.application.service;

import com.example.springdatabasicdemo.domain.dto.ProductDto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Интерфейс сервиса для работы с товарами
 * Определяет бизнес-логику для операций с товарами
 */
public interface ProductService<ID> {
    
    // Базовые CRUD операции
    List<ProductDto> getAll();
    Optional<ProductDto> findProduct(ID id);
    ProductDto register(ProductDto product);
    void delete(ID id);
    ProductDto updateProduct(ID id, ProductDto product);
    
    // Кастомные операции поиска
    List<ProductDto> findProductsByName(String productName);
    List<ProductDto> findProductsByCategoryName(String categoryName);
    List<ProductDto> findProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
    List<ProductDto> findProductsBySupplierName(String supplierName);
    List<ProductDto> findProductsBySupplierId(ID supplierId);
    List<ProductDto> findProductsByCategoryId(ID categoryId);
    List<ProductDto> getTopProductsByRating(int limit);
}
