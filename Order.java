package com.farmconnect.model;

import java.time.LocalDateTime;

public class Order {

    private final int id;
    private final int productId;
    private final int buyerId;
    private final int quantity;
    private final double total;
    private final LocalDateTime createdAt;

    public Order(int id, int productId, int buyerId,
                 int quantity, double total) {

        this.id = id;
        this.productId = productId;
        this.buyerId = buyerId;
        this.quantity = quantity;
        this.total = total;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public int getProductId() {
        return productId;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Order ID: " + id
                + " | Product ID: " + productId
                + " | Buyer ID: " + buyerId
                + " | Quantity: " + quantity
                + " | Total: Rs." + total
                + " | Date: " + createdAt;
    }
}
