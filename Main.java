
package com.farmconnect;

import com.farmconnect.model.*;
import com.farmconnect.service.*;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ProductService productService = new ProductService();

    static OrderService orderService =
            new OrderService(productService);

    static Farmer farmer = new Farmer(1, "Dinesh");

    static Buyer buyer = new Buyer(1, "Customer");

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== FARMCONNECT =====");
            System.out.println("1. Farmer");
            System.out.println("2. Buyer");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    farmerMenu();
                    break;

                case 2:
                    buyerMenu();
                    break;

                case 3:
                    System.out.println("Thank you for using FarmConnect!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    public static void farmerMenu() {

        int choice;

        do {
            System.out.println("\n===== FARMER MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. View Inventory Value");
            System.out.println("6. Back");

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts(productService.getAllProducts());
                    break;

                case 3:
                    updateStock();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    System.out.println("Inventory Value: Rs. "
                            + productService.calculateInventoryValue());
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    public static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = readInt();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = readDouble();

        System.out.print("Enter Stock: ");
        int stock = readInt();

        try {
            Product product = new Product(
                    id, name, category, price, stock, farmer.getId()
            );

            productService.addProduct(product);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid product details: " + e.getMessage());
        }
    }

    public static void updateStock() {

        System.out.print("Enter Product ID: ");
        int id = readInt();

        System.out.print("Enter New Stock: ");
        int stock = readInt();

        try {
            if (productService.updateStock(id, stock)) {
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteProduct() {

        System.out.print("Enter Product ID: ");
        int id = readInt();

        if (productService.deleteProduct(id)) {
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    public static void buyerMenu() {

        int choice;

        do {
            System.out.println("\n===== BUYER MENU =====");
            System.out.println("1. View Available Products");
            System.out.println("2. Search Product");
            System.out.println("3. Sort Products by Price");
            System.out.println("4. Filter Products by Category");
            System.out.println("5. Place Order");
            System.out.println("6. View My Orders");
            System.out.println("7. View Total Sales");
            System.out.println("8. Back");

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    displayProducts(productService.getAvailableProducts());
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    displayProducts(productService.sortByPrice());
                    break;

                case 4:
                    filterProducts();
                    break;

                case 5:
                    placeOrder();
                    break;

                case 6:
                    displayOrders(orderService.getOrdersByBuyer(buyer.getId()));
                    break;

                case 7:
                    System.out.println("Total Sales: Rs. "
                            + orderService.getTotalSales());
                    break;

                case 8:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);
    }

    public static void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = readInt();

        Optional<Product> result = productService.findById(id);

        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println("Product not found!");
        }
    }

    public static void filterProducts() {

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        List<Product> filteredProducts = productService.filter(
                product -> product.getCategory().equalsIgnoreCase(category)
        );

        displayProducts(filteredProducts);
    }

    public static void placeOrder() {

        System.out.print("Enter Product ID: ");
        int productId = readInt();

        System.out.print("Enter Quantity: ");
        int quantity = readInt();

        Optional<Order> result = orderService.placeOrder(
                productId, buyer.getId(), quantity
        );

        if (result.isPresent()) {
            System.out.println("Order placed successfully!");
            System.out.println(result.get());
        } else {
            System.out.println("Order failed! Check product ID, quantity and stock.");
        }
    }

    public static void displayProducts(List<Product> products) {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    public static void displayOrders(List<Order> orders) {

        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
        }
    }

    public static int readInt() {
        return Integer.parseInt(sc.nextLine());
    }

    public static double readDouble() {
        return Double.parseDouble(sc.nextLine());
    }
}
