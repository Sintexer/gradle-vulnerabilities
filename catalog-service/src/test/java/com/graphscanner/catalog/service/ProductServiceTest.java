package com.graphscanner.catalog.service;

import com.graphscanner.catalog.domain.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Test
    void createsAndRetrievesProduct() {
        Product created = productService.createProduct("QRS-9999", "Test Widget", new BigDecimal("12.34"), "USD");

        Product found = productService.getProduct(created.getId());

        assertThat(found.getSku()).isEqualTo("QRS-9999");
        assertThat(found.getName()).isEqualTo("Test Widget");
    }

    @Test
    void rejectsInvalidSku() {
        assertThrows(IllegalArgumentException.class,
                () -> productService.createProduct("not-a-sku", "Test Widget", BigDecimal.TEN, "USD"));
    }

    @Test
    void throwsWhenProductMissing() {
        assertThrows(ProductNotFoundException.class, () -> productService.getProduct(999_999L));
    }
}
