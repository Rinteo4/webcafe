package com.example.webcafe.controller;

import com.example.webcafe.entity.Product;
import com.example.webcafe.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET ALL PRODUCTS
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productRepository.findById(id).orElse(null);
    }   

    // ADD PRODUCT
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
        
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product existing = productRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(productDetails.getName());
            existing.setPrice(productDetails.getPrice());
            existing.setDescription(productDetails.getDescription());
            existing.setImageUrl(productDetails.getImageUrl());
            existing.setCategory(productDetails.getCategory());
            return productRepository.save(existing);
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}   