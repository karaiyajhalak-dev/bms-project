package com.bms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bms.entity.Supplier;
import com.bms.entity.User;
import com.bms.service.SupplierService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping("/new")
    public String showForm(Model model) {

        model.addAttribute("supplier", new Supplier());

        return "supplier-form";
    }

    @PostMapping("/save")
    public String saveSupplier(Supplier supplier,
                               HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        supplier.setOwner(owner);

        supplierService.save(supplier);

        return "redirect:/suppliers/list";
    }

    @GetMapping("/list")
    public String listSuppliers(Model model,
                                HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        model.addAttribute(
                "suppliers",
                supplierService.getSuppliersByOwner(owner));

        return "supplier-list";
    }

    @GetMapping("/edit/{id}")
    public String editSupplier(@PathVariable Long id,
                               Model model) {

        model.addAttribute(
                "supplier",
                supplierService.getSupplierById(id));

        return "supplier-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteSupplier(@PathVariable Long id) {

        supplierService.deleteSupplier(id);

        return "redirect:/suppliers/list";
    }

}