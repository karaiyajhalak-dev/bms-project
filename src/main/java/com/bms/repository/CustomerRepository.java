package com.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bms.entity.Customer;
import com.bms.entity.User;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
	 List<Customer> findByOwner(User owner);
}
