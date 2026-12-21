package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. Get product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // 3. Add a new product
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // 4. Update an existing product
    public Optional<Product> updateProduct(Long id, Product productDetails) {

        return productRepository.findById(id).map(product -> {

            product.setName(productDetails.getName());
            product.setCategory(productDetails.getCategory());
            product.setPrice(productDetails.getPrice());

            return productRepository.save(product);
        });
    }

    // 5. Delete a product by ID
    public boolean deleteProductById(Long id) {

        if (!productRepository.existsById(id)) {
            return false;
        }

        productRepository.deleteById(id);
        return true;
    }
}





