package com.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bms.entity.Product;
import com.bms.entity.User;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByOwner(User owner);
}