package com.example.bai04.product;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final ConcurrentMap<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(3L);

    public ProductService() {
        products.put(1L, new Product(1L, "Laptop", "Laptop van phong", 1500.0, 10));
        products.put(2L, new Product(2L, "Mouse", "Chuot khong day", 25.0, 50));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    public Product create(Product product) {
        long id = product.getId() != null ? product.getId() : idSequence.getAndIncrement();
        Product created = copyOf(product);
        created.setId(id);
        products.put(id, created);
        return created;
    }

    public Optional<Product> update(Long id, Product product) {
        if (!products.containsKey(id)) {
            return Optional.empty();
        }

        Product updated = copyOf(product);
        updated.setId(id);
        products.put(id, updated);
        return Optional.of(updated);
    }

    public boolean delete(Long id) {
        return products.remove(id) != null;
    }

    private Product copyOf(Product product) {
        return new Product(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}
