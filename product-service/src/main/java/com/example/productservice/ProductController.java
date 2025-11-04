package com.example.productservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    // ✅ Injection du repository
    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // ➕ Ajouter un produit
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody Product product) {
        return repository.save(product);
    }

    // 📋 Afficher tous les produits
    @GetMapping
    public List<Product> getAll() {
        return repository.findAll();
    }

    // 🔍 Chercher un produit par ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
    }

    // ✏️ Modifier un produit
    @PutMapping("/{id}")
    public Product update(@PathVariable int id, @Valid @RequestBody Product product) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Produit introuvable pour mise à jour : " + id);
        }
        product.setProductId(id);
        return repository.save(product);
    }

    // ❌ Supprimer un produit
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Produit introuvable pour suppression : " + id);
        }
        repository.deleteById(id);
    }
}
