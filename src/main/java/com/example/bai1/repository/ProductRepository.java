package com.example.bai1.repository;

import com.example.bai1.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {
    private final List<Product> products = List.of(
            new Product("P001", "iPhone 16 Pro Max", 35000000),
            new Product("P002", "Samsung Galaxy S24 Ultra", 30000000),
            new Product("P003", "MacBook Pro M3", 45000000)
    );

    public List<Product> findAll() {
        return products;
    }

    public Product findById(String id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
