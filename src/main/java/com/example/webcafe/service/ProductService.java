package com.example.webcafe.service;

import java.util.List;

import com.example.webcafe.entity.Product;
import com.example.webcafe.repository.ProductRepository;

public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    public Product updateProduct(Long id, Product productDetails) {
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
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
