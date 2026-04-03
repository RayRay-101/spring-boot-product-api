package com.addoraymond.spring_boot_api.repository;

import com.addoraymond.spring_boot_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    //find product by category
    List<Product> findProductByCategory(String name);

    //find product with price less or equal to maxprice;
    List<Product> findProductByPriceLessThanEqual(Double maxprice);

    //find products containing name(case sensitive)
    List<Product> findProductByNameContainingIgnoreCase(String name);
}
