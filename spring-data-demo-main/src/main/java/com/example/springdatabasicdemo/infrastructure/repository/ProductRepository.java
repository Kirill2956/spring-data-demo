package com.example.springdatabasicdemo.infrastructure.repository;

import com.example.springdatabasicdemo.domain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Репозиторий для работы с товарами
 * Предоставляет методы для доступа к данным товаров
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    
    // Поиск по названию
    List<Product> findAllByName(String productName);
    
    // Поиск по категории
    List<Product> findAllByCategoryName(String categoryName);
    
    // Поиск по ID категории
    List<Product> findAllByCategoryId(int categoryId);
    
    // Поиск по диапазону цен
    List<Product> findAllByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    // Поиск по поставщику
    @Query("SELECT p FROM Product p JOIN p.suppliers s WHERE s.name = :supplierName")
    List<Product> findAllBySupplierName(@Param("supplierName") String supplierName);
    
    @Query("SELECT p FROM Product p JOIN p.suppliers s WHERE s.id = :supplierId")
    List<Product> findAllBySupplierId(@Param("supplierId") Integer supplierId);
    
    // Упрощенный запрос для получения товаров по названию
    @Query(value = "SELECT p FROM Product p WHERE p.name LIKE %:name% ORDER BY p.name")
    List<Product> getProductsByNameOrder(@Param(value = "name") String name);
}
