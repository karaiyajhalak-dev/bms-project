package com.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bms.entity.Supplier;
import com.bms.entity.User;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    List<Supplier> findByOwner(User owner);
}