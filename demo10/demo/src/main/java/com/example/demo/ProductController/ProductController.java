package com.example.demo.ProductController;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class ProductController {

    List<Product> products = new ArrayList<>();

    @GetMapping("/products")
    public List<Product> getProducts() {
        return products;
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody Product p) {
        products.add(p);
        return "Product added successfully";
    }

    @PutMapping("/products/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestBody Product newProduct) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(newProduct.getName());
                p.setCategory(newProduct.getCategory());
                p.setPrice(newProduct.getPrice());
                return "Product updated successfully";
            }
        }
        return "Product not found";
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                return "Product deleted successfully";
            }
        }
        return "Product not found";
    }
}