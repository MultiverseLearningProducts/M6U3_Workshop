package com.jse.module06.lab03.service;

import com.jse.module06.lab03.model.Product;
import com.jse.module06.lab03.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public List<Product> findByPriceLessThan(Double maxPrice) {
        return productRepository.findByPriceLessThan(maxPrice);
    }

    @Transactional
    public void createTwoProducts(Product first, Product second) {
        productRepository.save(first);
        productRepository.save(second);
    }
}
