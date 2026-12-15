package com.orderflow.product.repository;

import com.orderflow.product.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    void deletedById(Long id);
    List<Product> searchByCategory(String category);
}
