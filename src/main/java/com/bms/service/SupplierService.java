package com.bms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bms.entity.Supplier;
import com.bms.entity.User;
import com.bms.repository.SupplierRepository;

@Service
public class SupplierService {

    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository) {
        this.repository = repository;
    }

    public Supplier save(Supplier supplier) {
        return repository.save(supplier);
    }

    public List<Supplier> getSuppliersByOwner(User owner) {
        return repository.findByOwner(owner);
    }

    public Supplier getSupplierById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteSupplier(Long id) {
        repository.deleteById(id);
    }
    public long getTotalSuppliers(User owner) {

        return repository.findByOwner(owner).size();
    }
}