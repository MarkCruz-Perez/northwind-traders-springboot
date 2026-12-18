package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ProductService {


    //creating the property for the repository
    private ProductRepository productRepository;

    //the constructor that the repository is pass in to.
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts(){
        //use the repository to get all the products from the DB
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product) {

        //get the product we are tyring to update from the DB or say we couldnt find it
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

        //update the exisiting product with the data from the updated data passed in
        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setPrice(product.getPrice());

        //save the existing product with the updates
        return productRepository.save(existingProduct);

    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }


}
