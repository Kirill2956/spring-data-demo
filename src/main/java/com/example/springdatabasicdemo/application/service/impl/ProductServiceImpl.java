package com.example.springdatabasicdemo.application.service.impl;

import com.example.springdatabasicdemo.application.service.ProductService;
import com.example.springdatabasicdemo.domain.dto.ProductDto;
import com.example.springdatabasicdemo.infrastructure.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с товарами
 * Содержит бизнес-логику для операций с товарами
 */
@Service
public class ProductServiceImpl implements ProductService<Integer> {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<ProductDto> getAll() {
        return productRepository.findAll().stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProductDto> findProduct(Integer id) {
        return productRepository.findById(id)
                .map(product -> modelMapper.map(product, ProductDto.class));
    }

    @Override
    public ProductDto register(ProductDto productDto) {
        var product = modelMapper.map(productDto, com.example.springdatabasicdemo.domain.entity.Product.class);
        var savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct, ProductDto.class);
    }

    @Override
    public void delete(Integer id) {
        productRepository.deleteById(id);
    }

    @Override
    public ProductDto updateProduct(Integer id, ProductDto productDto) {
        var product = modelMapper.map(productDto, com.example.springdatabasicdemo.domain.entity.Product.class);
        product.setId(id);
        var updatedProduct = productRepository.save(product);
        return modelMapper.map(updatedProduct, ProductDto.class);
    }

    @Override
    public List<ProductDto> findProductsByName(String productName) {
        return productRepository.findAllByName(productName).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> findProductsByCategoryName(String categoryName) {
        return productRepository.findAllByCategoryName(categoryName).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> findProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findAllByPriceBetween(minPrice, maxPrice).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> findProductsBySupplierName(String supplierName) {
        return productRepository.findAllBySuppliersName(supplierName).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> findProductsBySupplierId(Integer supplierId) {
        return productRepository.findAllBySuppliersId(supplierId).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> findProductsByCategoryId(Integer categoryId) {
        return productRepository.findAllByCategoryId(categoryId).stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getTopProductsByRating(int limit) {
        return productRepository.getTopProductsByRating(limit).stream()
                .limit(limit)
                .map(product -> modelMapper.map(product, ProductDto.class))
                .collect(Collectors.toList());
    }
}
