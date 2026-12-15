package com.orderflow.product.service;

import com.orderflow.product.dto.ProductRequest;
import com.orderflow.product.entity.Product;
import com.orderflow.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(ProductRequest request) {
        Product product = new Product(
                null,
                request.name(),
                request.price(),
                request.category()
        );
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Optional<Product> updateProduct(
            Long id,
            ProductRequest request
    ) {
        Optional<Product> existingProduct = productRepository.findById(id);
        if (existingProduct.isEmpty()) {
            return Optional.empty();
        }

        Product updateProduct = new Product(
                id,
                request.name(),
                request.price(),
                request.category()
        );
        return Optional.of(productRepository.save(updateProduct));
    }

    public boolean deleteProduct(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isEmpty()) {
            return false;
        }

        productRepository.deletedById(id);
        return true;
    }

    public List<Product> searchByCategory(String category) {
        return productRepository.searchByCategory(category);
    }

}
