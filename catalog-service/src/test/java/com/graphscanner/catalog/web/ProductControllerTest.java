package com.graphscanner.catalog.web;

import com.graphscanner.catalog.domain.Product;
import com.graphscanner.catalog.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
class ProductControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ProductService productService;

    @Test
    void getProductReturnsSeededProduct() {
        Product product = productService.createProduct("LMN-4242", "Test Gadget", new BigDecimal("19.99"), "USD");

        ResponseEntity<Product> response = restTemplate.getForEntity("/products/" + product.getId(), Product.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getSku()).isEqualTo("LMN-4242");
    }

    @Test
    void getProductReturnsNotFoundForMissingProduct() {
        ResponseEntity<Product> response = restTemplate.getForEntity("/products/999999", Product.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
