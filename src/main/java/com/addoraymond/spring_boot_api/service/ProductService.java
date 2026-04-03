package com.addoraymond.spring_boot_api.service;

import com.addoraymond.spring_boot_api.model.Product;
import com.addoraymond.spring_boot_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //get all the product
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    //get product by id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    //get product by category
    public List<Product> getProductByCategory(String CategoryName) {
        return productRepository.findProductByCategory(CategoryName);
    }

    public List<Product> getProductsByPriceLessThanEqual(Double price) {
        return productRepository.findProductByPriceLessThanEqual(price);
    }

    public List<Product> getProductsByName(String name) {
        return productRepository.findProductByNameContainingIgnoreCase(name);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Product product) {
        productRepository.delete(product);
    }
}
