package com.kelvin.e_shop.repository;

import com.kelvin.e_shop.entities.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findProductById(String productId);
}
