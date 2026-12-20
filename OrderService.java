package com.farmconnect.service;

import com.farmconnect.model.Order;
import com.farmconnect.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderService {

    private final ProductService productService;
    private final List<Order> orders = new ArrayList<>();

    private int nextOrderId = 1;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    public Optional<Order> placeOrder(int productId, int buyerId, int quantity) {

        if (quantity <= 0) {
            return Optional.empty();
        }

        Optional<Product> result = productService.findById(productId);

        if (result.isEmpty()) {
            return Optional.empty();
        }

        Product product = result.get();

        if (product.getStock() < quantity) {
            return Optional.empty();
        }

        product.setStock(product.getStock() - quantity);

        double total = product.getPrice() * quantity;

        Order order = new Order(
                nextOrderId++,
                productId,
                buyerId,
                quantity,
                total
        );

        orders.add(order);

        return Optional.of(order);
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public List<Order> getOrdersByBuyer(int buyerId) {
        return orders.stream()
                .filter(order -> order.getBuyerId() == buyerId)
                .toList();
    }

    public double getTotalSales() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }
}
