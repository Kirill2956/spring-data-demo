package com.example.springdatabasicdemo.application.service.impl;

import com.example.springdatabasicdemo.application.service.CategoryService;
import com.example.springdatabasicdemo.domain.dto.CategoryDto;
import com.example.springdatabasicdemo.domain.entity.Category;
import com.example.springdatabasicdemo.infrastructure.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с категориями товаров
 * Содержит бизнес-логику для управления категориями
 */
@Service
public class CategoryServiceImpl implements CategoryService<Integer> {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<CategoryDto> getAll() {
        return categoryRepository.findAll().stream()
                .map((c) -> modelMapper.map(c, CategoryDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto register(CategoryDto category) {
        Category c = modelMapper.map(category, Category.class);
        return modelMapper.map(categoryRepository.save(c), CategoryDto.class);
    }

    @Override
    public Optional<CategoryDto> findCategory(Integer id) {
        return categoryRepository.findById(id)
                .map(cat -> modelMapper.map(cat, CategoryDto.class));
    }

    @Override
    public void delete(Integer id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public CategoryDto updateCategory(Integer id, CategoryDto categoryDto) {
        Category categoryNew = modelMapper.map(categoryDto, Category.class);
        categoryNew.setId(id);
        categoryRepository.save(categoryNew);
        return categoryDto;
    }

    @Override
    public List<CategoryDto> findCategoryByName(String name) {
        return categoryRepository.findAllByName(name).stream()
                .map((c) -> modelMapper.map(c, CategoryDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CategoryDto> findCategoryByWordInDescription(String word) {
        return categoryRepository.findAllByDescriptionContaining(word).stream()
                .map((c) -> modelMapper.map(c, CategoryDto.class))
                .collect(Collectors.toList());
    }
}

