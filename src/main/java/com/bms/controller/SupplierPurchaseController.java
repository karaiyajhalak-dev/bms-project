package com.bms.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bms.entity.SupplierPurchase;
import com.bms.entity.User;
import com.bms.service.ProductService;
import com.bms.service.SupplierPurchaseService;
import com.bms.service.SupplierService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/supplier-purchases")
public class SupplierPurchaseController {

    private final SupplierPurchaseService purchaseService;
    private final SupplierService supplierService;
    private final ProductService productService;

    public SupplierPurchaseController(
            SupplierPurchaseService purchaseService,
            SupplierService supplierService,
            ProductService productService) {

        this.purchaseService = purchaseService;
        this.supplierService = supplierService;
        this.productService = productService;
    }

    @GetMapping("/new")
    public String showForm(Model model,
                           HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        SupplierPurchase purchase = new SupplierPurchase();
        purchase.setPurchaseDate(LocalDate.now());

        model.addAttribute("purchase", purchase);

        model.addAttribute(
                "suppliers",
                supplierService.getSuppliersByOwner(owner));

        model.addAttribute(
                "products",
                productService.getProductsByOwner(owner));

        return "supplier-purchase-form";
    }

    @PostMapping("/save")
    public String savePurchase(
            SupplierPurchase purchase,
            HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        purchase.setOwner(owner);

        purchaseService.savePurchase(purchase);

        return "redirect:/supplier-purchases/list";
    }

    @GetMapping("/list")
    public String listPurchases(
            Model model,
            HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        model.addAttribute(
                "purchases",
                purchaseService.getPurchasesByOwner(owner));

        return "supplier-purchase-list";
    }
}