package com.example.review_service;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewRepository repository;

    public ReviewController(ReviewRepository repository) {
        this.repository = repository;
    }

    // 🟢 1️⃣ Obtenir tous les avis
    @GetMapping
    public List<Review> getAll() {
        return repository.findAll();
    }

    // 🟢 2️⃣ Obtenir les avis d’un produit spécifique
    @GetMapping("/{productId}")
    public List<Review> getByProductId(@PathVariable int productId) {
        return repository.findByProductId(productId);
    }

    // 🟢 3️⃣ Ajouter un nouvel avis
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Review create(@RequestBody Review review) {
        return repository.save(review);
    }

    // 🟢 4️⃣ Supprimer tous les avis d’un produit (optionnel, mais pratique)
    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByProductId(@PathVariable int productId) {
        repository.deleteAll(repository.findByProductId(productId));
    }
}
