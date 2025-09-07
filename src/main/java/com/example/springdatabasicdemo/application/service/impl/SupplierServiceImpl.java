package com.example.springdatabasicdemo.application.service.impl;

import com.example.springdatabasicdemo.application.service.SupplierService;
import com.example.springdatabasicdemo.domain.dto.SupplierDto;
import com.example.springdatabasicdemo.domain.entity.Supplier;
import com.example.springdatabasicdemo.infrastructure.repository.SupplierRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с поставщиками
 * Содержит бизнес-логику для управления поставщиками
 */
@Service
public class SupplierServiceImpl implements SupplierService<Integer> {
    
    @Autowired
    private SupplierRepository supplierRepository;
    
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<SupplierDto> getAll() {
        return supplierRepository.findAll().stream()
                .map((s) -> modelMapper.map(s, SupplierDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SupplierDto> findSupplier(Integer id) {
        return supplierRepository.findById(id)
                .map(supplier -> modelMapper.map(supplier, SupplierDto.class));
    }

    @Override
    public SupplierDto register(SupplierDto supplier) {
        Supplier s = modelMapper.map(supplier, Supplier.class);
        return modelMapper.map(supplierRepository.save(s), SupplierDto.class);
    }

    @Override
    public void delete(Integer id) {
        supplierRepository.deleteById(id);
    }

    @Override
    public SupplierDto updateSupplier(Integer id, SupplierDto supplierDto) {
        Supplier supplierNew = modelMapper.map(supplierDto, Supplier.class);
        supplierNew.setId(id);
        supplierRepository.save(supplierNew);
        return supplierDto;
    }

    @Override
    public List<SupplierDto> findSupplierByName(String name) {
        return supplierRepository.findAllByName(name).stream()
                .map((s) -> modelMapper.map(s, SupplierDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<SupplierDto> findSupplierByContactPerson(String contactPerson) {
        return supplierRepository.findAllByContactPerson(contactPerson).stream()
                .map((s) -> modelMapper.map(s, SupplierDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<SupplierDto> findSupplierByContractDateRange(LocalDate from, LocalDate until) {
        return supplierRepository.findAllByContractDateBetween(from, until).stream()
                .map((s) -> modelMapper.map(s, SupplierDto.class))
                .collect(Collectors.toList());
    }
}

