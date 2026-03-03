package com.jse.module06.lab03.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Use JdbcTemplate for a custom query (e.g. count or aggregate).
 * Complete the method below using JdbcTemplate.
 */
@Service
public class ProductReportService {

    private final JdbcTemplate jdbcTemplate;

    public ProductReportService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Return the number of products in the PRODUCT table.
     * Use JdbcTemplate.queryForObject or similar.
     */
    public int getProductCount() {
        // TODO: Execute "SELECT COUNT(*) FROM PRODUCT" using jdbcTemplate
        throw new UnsupportedOperationException("Implement using JdbcTemplate");
    }
}
