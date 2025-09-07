package com.example.springdatabasicdemo.presentation.controller;

import com.example.springdatabasicdemo.application.service.ProductService;
import com.example.springdatabasicdemo.domain.dto.ProductDto;
import com.example.springdatabasicdemo.presentation.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * REST контроллер для работы с товарами
 * Обрабатывает HTTP-запросы и делегирует выполнение сервисам
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService<Integer> productService;

    // Базовые CRUD операции
    @GetMapping
    List<ProductDto> getAllProducts() {
        return productService.getAll();
    }

    @PostMapping
    ProductDto createProduct(@RequestBody ProductDto newProduct) {
        return productService.register(newProduct);
    }

    @GetMapping("/{id}")
    ProductDto getProductById(@PathVariable Integer id) throws Throwable {
        return productService.findProduct(id)
                .orElseThrow(() -> new NotFoundException("Could not find product with id: " + id));
    }

    @DeleteMapping("/{id}")
    void deleteProduct(@PathVariable Integer id) throws Throwable {
        productService.findProduct(id)
                .orElseThrow(() -> new NotFoundException("Could not find product with id: " + id));
        productService.delete(id);
    }

    @PutMapping("/{id}")
    ProductDto updateProduct(@PathVariable Integer id, @RequestBody ProductDto updatedProduct) {
        return productService.updateProduct(id, updatedProduct);
    }

    // Кастомные операции поиска
    @GetMapping("/category/{name}")
    List<ProductDto> findProductsByCategoryName(@PathVariable String name) {
        List<ProductDto> products = productService.findProductsByCategoryName(name);
        if (products.isEmpty()) {
            throw new NotFoundException("Could not find products in category: " + name);
        }
        return products;
    }

    @GetMapping("/name/{name}")
    List<ProductDto> findProductsByName(@PathVariable String name) {
        List<ProductDto> products = productService.findProductsByName(name);
        if (products.isEmpty()) {
            throw new NotFoundException("Could not find products with name: " + name);
        }
        return products;
    }

    @GetMapping("/price-range")
    List<ProductDto> findProductsByPriceRange(@RequestParam BigDecimal minPrice, @RequestParam BigDecimal maxPrice) {
        List<ProductDto> products = productService.findProductsByPriceRange(minPrice, maxPrice);
        if (products.isEmpty()) {
            throw new NotFoundException("Could not find products in price range: " + minPrice + " - " + maxPrice);
        }
        return products;
    }

    @GetMapping("/supplier/{name}")
    List<ProductDto> findProductsBySupplierName(@PathVariable String name) {
        List<ProductDto> products = productService.findProductsBySupplierName(name);
        if (products.isEmpty()) {
            throw new NotFoundException("Could not find products from supplier: " + name);
        }
        return products;
    }

    @GetMapping("/top/{limit}")
    List<ProductDto> getTopRatedProducts(@PathVariable int limit) {
        if (limit <= 0) {
            throw new NotFoundException("Limit must be greater than 0!");
        }
        return productService.getTopProductsByRating(limit);
    }
}
