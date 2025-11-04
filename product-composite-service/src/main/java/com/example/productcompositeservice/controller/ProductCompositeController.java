package com.example.productcompositeservice.controller;

import com.example.productcompositeservice.dto.Product;
import com.example.productcompositeservice.service.ProductCompositeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/composite/products")
@RequiredArgsConstructor
public class ProductCompositeController {

    private final ProductCompositeService productCompositeService;

    @GetMapping("/{productId}")
    public CompletableFuture<Product> getProduct(@PathVariable Long productId) {
        return productCompositeService.getProductById(productId);

    }
}
