package com.orderflow.product.repository;

import com.orderflow.product.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> products = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(100);

    @Override
    public Product save(Product product) {
        Long id = product.id();

        if (id == null) {
            id = idGenerator.incrementAndGet();
        }

        Product savedProduct = new Product(
                id,
                product.name(),
                product.price(),
                product.category()
        );

        products.put(id, savedProduct);
        return savedProduct;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public void deletedById(Long id) {
        products.remove(id);
    }

    @Override
    public List<Product> searchByCategory(String search) {
        return products.values()
                .stream()
                .filter(product -> product.category().equalsIgnoreCase(search)).toList();
    }


}
