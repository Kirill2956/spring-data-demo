package com.example.springdatabasicdemo.presentation.controller;

import com.example.springdatabasicdemo.application.service.CategoryService;
import com.example.springdatabasicdemo.application.service.ProductService;
import com.example.springdatabasicdemo.domain.dto.CategoryDto;
import com.example.springdatabasicdemo.domain.dto.ProductDto;
import com.example.springdatabasicdemo.presentation.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST контроллер для работы с категориями товаров
 * Обрабатывает HTTP-запросы и делегирует выполнение сервисам
 */
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService<Integer> categoryService;

    @Autowired
    private ProductService<Integer> productService;

    // Базовые CRUD операции
    @GetMapping
    List<CategoryDto> getAllCategories() {
        return categoryService.getAll();
    }

    @PostMapping
    CategoryDto createCategory(@RequestBody CategoryDto categoryDto) {
        return categoryService.register(categoryDto);
    }

    @GetMapping("/{id}")
    CategoryDto getCategoryById(@PathVariable Integer id) throws Throwable {
        return categoryService.findCategory(id)
                .orElseThrow(() -> new NotFoundException("Could not find category with id: " + id));
    }

    @DeleteMapping("/{id}")
    void deleteCategory(@PathVariable Integer id) {
        List<ProductDto> productsForDelete = productService.findProductsByCategoryId(id);
        if (productsForDelete.isEmpty()) {
            throw new NotFoundException("Could not find category with id: " + id);
        }
        // Удаляем все товары в категории перед удалением категории
        for (ProductDto productDto : productsForDelete) {
            productService.delete(productDto.id);
        }
        categoryService.delete(id);
    }

    @PutMapping("/{id}")
    CategoryDto updateCategory(@PathVariable Integer id, @RequestBody CategoryDto updatedCategory) {
        return categoryService.updateCategory(id, updatedCategory);
    }

    // Кастомные операции поиска
    @GetMapping("/name/{name}")
    List<CategoryDto> findCategoryByName(@PathVariable String name) {
        List<CategoryDto> categories = categoryService.findCategoryByName(name);
        if (categories.isEmpty()) {
            throw new NotFoundException("Could not find category with name: " + name);
        }
        return categories;
    }

    @GetMapping("/description/{word}")
    List<CategoryDto> findCategoryByWordInDescription(@PathVariable String word) {
        List<CategoryDto> categories = categoryService.findCategoryByWordInDescription(word);
        if (categories.isEmpty()) {
            throw new NotFoundException("Could not find categories with word '" + word + "' in description");
        }
        return categories;
    }
}


