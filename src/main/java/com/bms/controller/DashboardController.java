package com.bms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bms.entity.User;
import com.bms.service.CustomerService;
import com.bms.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

    private final CustomerService customerService;
	private final ProductService productService;

    public DashboardController(CustomerService customerService,ProductService productService) {
        this.customerService = customerService;
        this.productService = productService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model,
                            HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        if(owner == null){
            return "redirect:/login";
        }

        model.addAttribute("ownerName", owner.getName());

        model.addAttribute(
                "totalCustomers",
                customerService.getTotalCustomers(owner));

        model.addAttribute(
                "totalProducts",
                productService.getTotalProducts(owner));

        model.addAttribute(
                "totalPending",
                customerService.getTotalPendingAmount(owner));

        model.addAttribute(
                "lowStockProducts",
                productService.getLowStockCount(owner));

        return "dashboard";
    }
}