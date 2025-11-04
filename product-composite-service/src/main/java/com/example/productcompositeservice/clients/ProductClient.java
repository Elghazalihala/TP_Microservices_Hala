package com.example.productcompositeservice.clients;

import com.example.productcompositeservice.dto.Product;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.concurrent.CompletableFuture;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/{productId}")
    @CircuitBreaker(name = "productService", fallbackMethod = "getDefaultProduct")
    @Retry(name = "productService")
    @TimeLimiter(name = "productService")
    CompletableFuture<Product> getProduct(@PathVariable Long productId);

    default CompletableFuture<Product> getDefaultProduct(Long productId, Throwable t) {
        Product fallback = new Product();
        fallback.setProductId(productId);
        fallback.setName("Produit indisponible");
        fallback.setWeight(0.0);
        return CompletableFuture.completedFuture(fallback);
    }
}
