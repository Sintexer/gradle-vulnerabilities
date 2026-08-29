package com.graphscanner.catalog.service;

import com.graphscanner.catalog.domain.Product;
import com.graphscanner.catalog.repository.ProductRepository;
import com.graphscanner.common.Money;
import com.graphscanner.common.SkuValidator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product createProduct(String sku, String name, BigDecimal price, String currency) {
        if (!SkuValidator.isValid(sku)) {
            throw new IllegalArgumentException("Invalid SKU: " + sku);
        }
        Money money = new Money(price, currency);
        Product product = new Product(sku, name, money.getAmount(), money.getCurrency());
        return productRepository.save(product);
    }
}
