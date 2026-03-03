package com.jse.module06.lab03.repository;

import com.jse.module06.lab03.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByPriceLessThan(Double maxPrice);
}
