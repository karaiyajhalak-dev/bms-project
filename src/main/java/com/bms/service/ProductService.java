package com.bms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bms.entity.Product;
import com.bms.entity.User;
import com.bms.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getProductsByOwner(User owner) {
        return productRepository.findByOwner(owner);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public long getTotalProducts(User owner) {
        return productRepository.findByOwner(owner).size();
    }
    public long getLowStockCount(User owner) {

        return productRepository.findByOwner(owner)
                .stream()
                .filter(product ->
                        product.getQuantity() != null &&
                        product.getQuantity() <= 10)
                .count();
    }
    
}