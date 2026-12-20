
package com.farmconnect.model;

public class Product implements Comparable<Product> {

    private final int id;
    private final String name;
    private final String category;
    private final double price;
    private int stock;
    private final int farmerId;

    public Product(int id, String name, String category,
                   double price, int stock, int farmerId) {

        if (id <= 0 || name == null || name.isBlank()
                || price < 0 || stock < 0) {
            throw new IllegalArgumentException("Invalid product details.");
        }

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.farmerId = farmerId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.stock = stock;
    }

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | " + name
                + " | " + category
                + " | Rs." + price
                + " | Stock: " + stock;
    }
}
