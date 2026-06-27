package com.bms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bms.entity.Product;
import com.bms.entity.User;
import com.bms.entity.Worker;
import com.bms.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Show Add Product Form
    @GetMapping("/new")
    public String showForm(Model model) {

        model.addAttribute("product", new Product());

        return "product-form";
    }

    // Save Product
    @PostMapping("/save")
    public String saveProduct(Product product,
                              HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        if(owner != null){

            product.setOwner(owner);

        }else{

            Worker worker =
                    (Worker) session.getAttribute("loggedInWorker");

            if(worker != null){
                product.setOwner(worker.getOwner());
            }else{
                return "redirect:/login";
            }
        }

        productService.save(product);

        return "redirect:/products/list";
    }

    // Product List
    @GetMapping("/list")
    public String listProducts(Model model,
                               HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        if(owner != null){

            model.addAttribute(
                    "products",
                    productService.getProductsByOwner(owner));

            return "product-list";
        }

        Worker worker =
                (Worker) session.getAttribute("loggedInWorker");

        if(worker != null){

            model.addAttribute(
                    "products",
                    productService.getProductsByOwner(
                            worker.getOwner()));

            return "product-list";
        }

        return "redirect:/login";
    }

    // Edit Product
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id,
                              Model model) {

        model.addAttribute(
                "product",
                productService.getProductById(id));

        return "product-form";
    }

    // Delete Product
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "redirect:/products/list";
    }

}