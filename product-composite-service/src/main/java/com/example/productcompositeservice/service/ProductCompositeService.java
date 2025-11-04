package com.example.productcompositeservice.service;

import com.example.productcompositeservice.clients.ProductClient;
import com.example.productcompositeservice.dto.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class ProductCompositeService {

    private final ProductClient productClient;

    public CompletableFuture<Product> getProductById(Long productId) {
        return productClient.getProduct(productId)
                .exceptionally(throwable -> {
                    // Fallback local si erreur non gérée
                    Product fallback = new Product();
                    fallback.setProductId(productId);
                    fallback.setName("Produit indisponible");
                    fallback.setWeight(0.0);
                    return fallback;
                });
    }
}
