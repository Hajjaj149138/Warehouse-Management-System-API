package com.hajjaj.warehouse.controller;

import com.hajjaj.warehouse.dto.APIResponse;
import com.hajjaj.warehouse.entity.Product;
import com.hajjaj.warehouse.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public ResponseEntity<APIResponse<Product>> addProduct(@RequestBody Product product) {
        Product saved = service.saveProduct(product);
        return new ResponseEntity<>(new APIResponse<>("Success", "Product added successfully", saved), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Product>> getProduct(@PathVariable Long id) {
        return service.getProductById(id)
                .map(p -> ResponseEntity.ok(new APIResponse<>("Success", "Product found", p)))
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    @PutMapping("/{id}/stock")
    public ResponseEntity<APIResponse<Product>> updateStock(@PathVariable Long id, @RequestParam Integer quantity) {
        Product updated = service.updateStock(id, quantity);
        return ResponseEntity.ok(new APIResponse<>("Success", "Stock updated", updated));
    }
}