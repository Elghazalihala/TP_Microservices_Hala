package com.example.recommendation_service;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationRepository repository;

    public RecommendationController(RecommendationRepository repository) {
        this.repository = repository;
    }

    // Ajouter une recommandation
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Recommendation create(@Valid @RequestBody Recommendation recommendation) {
        return repository.save(recommendation);
    }

    // Afficher toutes les recommandations
    @GetMapping
    public List<Recommendation> getAll() {
        return repository.findAll();
    }

    // Chercher par ID
    @GetMapping("/{id}")
    public Recommendation getById(@PathVariable int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recommendation non trouvée avec id : " + id));
    }

    // Modifier une recommandation
    @PutMapping("/{id}")
    public Recommendation update(@PathVariable int id, @Valid @RequestBody Recommendation recommendation) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Recommendation introuvable : " + id);
        }
        recommendation.setId(id);
        return repository.save(recommendation);
    }

    // Supprimer une recommandation
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Recommendation introuvable : " + id);
        }
        repository.deleteById(id);
    }
}
