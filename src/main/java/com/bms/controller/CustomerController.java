package com.bms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bms.entity.Customer;
import com.bms.entity.User;
import com.bms.entity.Worker;
import com.bms.service.CustomerService;
import com.bms.service.WorkerService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customers")
public class CustomerController {
	
	private final CustomerService customerService;
	
	@GetMapping("/new")
	public String showForm(Model model) {

	    model.addAttribute("customer", new Customer());

	    return "customer-form";
	}
	
	@PostMapping("/save")
	public String saveCustomer(Customer customer,
	                           HttpSession session) {

	    User owner = (User) session.getAttribute("loggedInUser");

	    if (owner != null) {
	        customer.setOwner(owner);
	    } else {
	        Worker worker = (Worker) session.getAttribute("loggedInWorker");

	        if (worker != null) {
	            customer.setOwner(worker.getOwner());
	        } else {
	            return "redirect:/login";
	        }
	    }

	    customerService.save(customer);

	    return "redirect:/customers/list";
	}
	
	@GetMapping("/list")
	public String listCustomers(Model model,
	                            HttpSession session) {
		
		System.out.println("LoggedInUser : " + session.getAttribute("loggedInUser"));
		System.out.println("LoggedInWorker : " + session.getAttribute("loggedInWorker"));

	    User owner =
	            (User) session.getAttribute("loggedInUser");

	    if(owner != null){

	        model.addAttribute(
	                "customers",
	                customerService.getCustomersByOwner(owner));

	        return "customer-list";
	    }

	    Worker worker =
	            (Worker) session.getAttribute("loggedInWorker");

	    if(worker != null){

	        model.addAttribute(
	                "customers",
	                customerService.getCustomersByOwner(
	                        worker.getOwner()));

	        return "customer-list";
	    }

	    return "redirect:/login";
	}
	
	@GetMapping("/edit/{id}")
	public String editCustomer(@PathVariable Long id,
	                           Model model) {

	    Customer customer =
	            customerService.getCustomerById(id);

	    model.addAttribute("customer", customer);

	    return "customer-form";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Long id) {

	    customerService.deleteCustomer(id);

	    return "redirect:/customers/list";
	}
	
	private final WorkerService workerService;

	public CustomerController(CustomerService customerService,
	                          WorkerService workerService) {

	    this.customerService = customerService;
	    this.workerService = workerService;
	}
}
