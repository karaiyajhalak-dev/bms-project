package com.bms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bms.entity.Customer;
import com.bms.entity.User;
import com.bms.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository repository;
	
	public Customer save(Customer customer) {
		return repository.save(customer);	
		}
	
	public List<Customer> getAllCustomers(){
		return repository.findAll();
	}
	public Customer getCustomerById(Long id) {

	    return repository
	            .findById(id)
	            .orElse(null);
	}
	public void deleteCustomer(Long id) {

	    repository.deleteById(id);

	}
	public long getTotalCustomers(User owner) {

	    return repository.findByOwner(owner).size();
	}
	
	public Double getTotalPendingAmount(User owner) {

	    return repository.findByOwner(owner)
	            .stream()
	            .mapToDouble(customer ->
	                    customer.getPendingAmount() == null
	                    ? 0
	                    : customer.getPendingAmount())
	            .sum();
	}
	
	public List<Customer> getCustomersByOwner(User owner){

	    return repository.findByOwner(owner);
	}
	public int getTotalCustomersByOwner(User owner) {

	    return repository.findByOwner(owner).size();
	}

	public double getTotalPendingAmountByOwner(User owner) {

	    return repository.findByOwner(owner)
	            .stream()
	            .mapToDouble(c -> c.getPendingAmount() == null ? 0 : c.getPendingAmount())
	            .sum();
	}
}
