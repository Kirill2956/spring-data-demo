package com.example.springdatabasicdemo.presentation.controller;

import com.example.springdatabasicdemo.application.service.ProductService;
import com.example.springdatabasicdemo.application.service.SupplierService;
import com.example.springdatabasicdemo.domain.dto.ProductDto;
import com.example.springdatabasicdemo.domain.dto.SupplierDto;
import com.example.springdatabasicdemo.presentation.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST контроллер для работы с поставщиками
 * Обрабатывает HTTP-запросы и делегирует выполнение сервисам
 */
@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService<Integer> supplierService;

    @Autowired
    private ProductService<Integer> productService;

    // Базовые CRUD операции
    @GetMapping
    List<SupplierDto> getAllSuppliers() {
        return supplierService.getAll();
    }

    @PostMapping
    SupplierDto createSupplier(@RequestBody SupplierDto supplierDto) {
        return supplierService.register(supplierDto);
    }

    @GetMapping("/{id}")
    SupplierDto getSupplierById(@PathVariable Integer id) throws Throwable {
        return supplierService.findSupplier(id)
                .orElseThrow(() -> new NotFoundException("Could not find supplier with id: " + id));
    }

    @DeleteMapping("/{id}")
    void deleteSupplier(@PathVariable Integer id) {
        List<ProductDto> productsForDelete = productService.findProductsBySupplierId(id);
        if (productsForDelete.isEmpty()) {
            throw new NotFoundException("Could not find supplier with id: " + id);
        }
        // Удаляем все товары поставщика перед удалением поставщика
        for (ProductDto productDto : productsForDelete) {
            productService.delete(productDto.id);
        }
        supplierService.delete(id);
    }

    @PutMapping("/{id}")
    SupplierDto updateSupplier(@PathVariable Integer id, @RequestBody SupplierDto updatedSupplier) {
        return supplierService.updateSupplier(id, updatedSupplier);
    }

    // Кастомные операции поиска
    @GetMapping("/name/{name}")
    List<SupplierDto> findSupplierByName(@PathVariable String name) {
        List<SupplierDto> suppliers = supplierService.findSupplierByName(name);
        if (suppliers.isEmpty()) {
            throw new NotFoundException("Could not find supplier with name: " + name);
        }
        return suppliers;
    }

    @GetMapping("/contact/{contactPerson}")
    List<SupplierDto> findSupplierByContactPerson(@PathVariable String contactPerson) {
        List<SupplierDto> suppliers = supplierService.findSupplierByContactPerson(contactPerson);
        if (suppliers.isEmpty()) {
            throw new NotFoundException("Could not find supplier with contact person: " + contactPerson);
        }
        return suppliers;
    }

    @GetMapping("/contract-date")
    List<SupplierDto> findSupplierByContractDateRange(@RequestBody String dateRange) {
        LocalDate from = LocalDate.parse(dateRange.split(" ")[0]);
        LocalDate until = LocalDate.parse(dateRange.split(" ")[1]);
        List<SupplierDto> suppliers = supplierService.findSupplierByContractDateRange(from, until);
        if (suppliers.isEmpty()) {
            throw new NotFoundException("Could not find suppliers in date range: " + dateRange + 
                    "\nYour request must be: 'YYYY-MM-DD YYYY-MM-DD'");
        }
        return suppliers;
    }
}


