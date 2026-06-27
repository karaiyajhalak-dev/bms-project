package com.bms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bms.entity.Product;
import com.bms.entity.Supplier;
import com.bms.entity.SupplierPurchase;
import com.bms.entity.User;
import com.bms.repository.SupplierPurchaseRepository;

@Service
public class SupplierPurchaseService {

    private final SupplierPurchaseRepository repository;

    private final ProductService productService;

    public SupplierPurchaseService(
            SupplierPurchaseRepository repository,
            ProductService productService) {

        this.repository = repository;
        this.productService = productService;
    }

    public SupplierPurchase savePurchase(
            SupplierPurchase purchase){

        // Calculate Total

        double total =
                purchase.getQuantity()
                * purchase.getPurchasePrice();

        purchase.setTotalAmount(total);

        // Calculate Remaining

        double remaining =
                total - purchase.getPaidAmount();

        purchase.setRemainingAmount(remaining);

        // Save Purchase

        SupplierPurchase savedPurchase =
                repository.save(purchase);

        // Increase Product Stock

        Product product =
                purchase.getProduct();

        product.setQuantity(
                product.getQuantity()
                + purchase.getQuantity());

        productService.save(product);

        return savedPurchase;
    }

    public List<SupplierPurchase> getPurchasesByOwner(
            User owner){

        return repository.findByOwner(owner);
    }

    public List<SupplierPurchase> getPurchasesBySupplier(
            Supplier supplier,
            User owner){

        return repository.findBySupplierAndOwner(
                supplier,
                owner);
    }

    public void deletePurchase(Long id){

        repository.deleteById(id);

    }

}