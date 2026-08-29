package com.graphscanner.order.service;

import com.graphscanner.catalog.domain.Product;
import com.graphscanner.catalog.service.ProductService;
import com.graphscanner.order.domain.Order;
import com.graphscanner.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepository, ProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    public Order placeOrder(Long productId, int quantity) {
        Product product = productService.getProduct(productId);
        BigDecimal totalPrice = product.getPrice().multiply(BigDecimal.valueOf(quantity));
        Order order = new Order(productId, quantity, totalPrice);
        return orderRepository.save(order);
    }
}
