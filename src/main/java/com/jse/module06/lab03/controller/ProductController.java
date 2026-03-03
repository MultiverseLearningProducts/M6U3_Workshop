package com.jse.module06.lab03.controller;

import com.jse.module06.lab03.model.Product;
import com.jse.module06.lab03.service.ProductReportService;
import com.jse.module06.lab03.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductReportService productReportService;

    public ProductController(ProductService productService, ProductReportService productReportService) {
        this.productService = productService;
        this.productReportService = productReportService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.findAll();
    }

    @GetMapping("/below")
    public List<Product> getProductsBelowPrice(@RequestParam Double maxPrice) {
        return productService.findByPriceLessThan(maxPrice);
    }

    @GetMapping("/count")
    public Map<String, Integer> getProductCount() {
        // Will work after you implement ProductReportService.getProductCount()
        int count = productReportService.getProductCount();
        return Map.of("count", count);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.status(201).body(productService.save(product));
    }
}
