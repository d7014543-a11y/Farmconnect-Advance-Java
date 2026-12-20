
package com.farmconnect.service;

import com.farmconnect.model.Product;

import java.util.*;
import java.util.stream.Collectors;

public class ProductService {

    private final List<Product> products = new ArrayList<>();

    private final Set<Integer> productIds = new HashSet<>();

    private final Map<Integer, Product> productMap = new HashMap<>();

    public void addProduct(Product product) {

        if (!productIds.add(product.getId())) {
            throw new IllegalArgumentException(
                    "Product ID already exists.");
        }

        products.add(product);
        productMap.put(product.getId(), product);

        System.out.println("Product added successfully!");
    }

    public Optional<Product> findById(int id) {

        return Optional.ofNullable(productMap.get(id));
    }

    public boolean updateStock(int id, int newStock) {

        Optional<Product> product = findById(id);

        if (product.isEmpty()) {
            return false;
        }

        product.get().setStock(newStock);

        return true;
    }

    public boolean deleteProduct(int id) {

        Product product = productMap.remove(id);

        if (product == null) {
            return false;
        }

        products.remove(product);
        productIds.remove(id);

        return true;
    }

    public List<Product> getAllProducts() {

        return new ArrayList<>(products);
    }

    public List<Product> getAvailableProducts() {

        return products.stream()
                .filter(product -> product.getStock() > 0)
                .collect(Collectors.toList());
    }

    public List<Product> sortByPrice() {

        return products.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Product> filter(ProductFilter condition) {

        return products.stream()
                .filter(condition::test)
                .collect(Collectors.toList());
    }

    public double calculateInventoryValue() {

        return products.stream()
                .mapToDouble(product ->
                        product.getPrice() * product.getStock())
                .sum();
    }
}
