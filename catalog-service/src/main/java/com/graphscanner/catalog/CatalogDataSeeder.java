package com.graphscanner.catalog;

import com.graphscanner.catalog.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CatalogDataSeeder implements CommandLineRunner {

    private final ProductService productService;

    public CatalogDataSeeder(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void run(String... args) {
        productService.createProduct("ABC-1234", "Wireless Mouse", new BigDecimal("29.99"), "USD");
        productService.createProduct("XYZ-5678", "Mechanical Keyboard", new BigDecimal("89.99"), "USD");
    }
}
