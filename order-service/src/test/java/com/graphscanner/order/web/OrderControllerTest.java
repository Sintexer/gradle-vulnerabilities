package com.graphscanner.order.web;

import com.graphscanner.catalog.domain.Product;
import com.graphscanner.catalog.service.ProductService;
import com.graphscanner.order.domain.Order;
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
class OrderControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ProductService productService;

    @Test
    void placesOrderAgainstExistingProduct() {
        Product product = productService.createProduct("ORD-1001", "Order Test Product", new BigDecimal("10.00"), "USD");

        OrderRequest request = new OrderRequest();
        request.setProductId(product.getId());
        request.setQuantity(3);

        ResponseEntity<Order> response = restTemplate.postForEntity("/orders", request, Order.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody().getTotalPrice()).isEqualByComparingTo("30.00");
    }

    @Test
    void rejectsOrderForMissingProduct() {
        OrderRequest request = new OrderRequest();
        request.setProductId(999_999L);
        request.setQuantity(1);

        ResponseEntity<String> response = restTemplate.postForEntity("/orders", request, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
