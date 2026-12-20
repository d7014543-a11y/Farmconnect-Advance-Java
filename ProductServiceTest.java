
package com.farmconnect.service;

import com.farmconnect.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void testAddProduct() {

        Product product = new Product(
                1, "Rice", "Grains", 50.0, 100, 1
        );

        productService.addProduct(product);

        assertEquals(1, productService.getAllProducts().size());
    }

    @Test
    void testFindProduct() {

        Product product = new Product(
                1, "Rice", "Grains", 50.0, 100, 1
        );

        productService.addProduct(product);

        Optional<Product> result = productService.findById(1);

        assertTrue(result.isPresent());
        assertEquals("Rice", result.get().getName());
    }

    @Test
    void testFindMissingProduct() {

        Optional<Product> result = productService.findById(99);

        assertTrue(result.isEmpty());
    }

    @Test
    void testUpdateStock() {

        Product product = new Product(
                1, "Rice", "Grains", 50.0, 100, 1
        );

        productService.addProduct(product);

        boolean updated = productService.updateStock(1, 50);

        assertTrue(updated);
        assertEquals(50, productService.findById(1).get().getStock());
    }

    @Test
    void testDeleteProduct() {

        Product product = new Product(
                1, "Rice", "Grains", 50.0, 100, 1
        );

        productService.addProduct(product);

        boolean deleted = productService.deleteProduct(1);

        assertTrue(deleted);
        assertEquals(0, productService.getAllProducts().size());
    }

    @Test
    void testDuplicateProduct() {

        Product first = new Product(
                1, "Rice", "Grains", 50.0, 100, 1
        );

        Product second = new Product(
                1, "Wheat", "Grains", 40.0, 80, 1
        );

        productService.addProduct(first);

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.addProduct(second)
        );
    }

    @Test
    void testAvailableProducts() {

        Product available = new Product(
                1, "Rice", "Grains", 50.0, 100, 1
        );

        Product unavailable = new Product(
                2, "Wheat", "Grains", 40.0, 0, 1
        );

        productService.addProduct(available);
        productService.addProduct(unavailable);

        assertEquals(1, productService.getAvailableProducts().size());
    }
}
