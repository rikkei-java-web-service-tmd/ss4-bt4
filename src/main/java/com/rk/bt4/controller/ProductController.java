package com.rk.bt4.controller;

import com.rk.bt4.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 1500.0, 10));
        products.add(new Product("P002", "Mouse", 25.0, 50));
        products.add(new Product("P003", "Keyboard", 75.0, 30));
    }

    @GetMapping
    public List<Product> getProducts() {
        return products;
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        products.add(product);
        return product;
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product request
    ) {
        for (Product product : products) {
            if (product.getProductId().equalsIgnoreCase(productId)) {
                product.setProductName(request.getProductName());
                product.setPrice(request.getPrice());
                product.setQuantity(request.getQuantity());

                return ResponseEntity.ok(product);
            }
        }

        return ResponseEntity.status(404).body("Product with ID " + productId + " does not exist.");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {
        for (Product product : products) {
            if (product.getProductId().equalsIgnoreCase(productId)) {
                products.remove(product);
                return ResponseEntity.ok("Product with ID " + productId + " has been deleted successfully.");
            }
        }

        return ResponseEntity.status(404).body("Product with ID " + productId + " does not exist.");
    }
}