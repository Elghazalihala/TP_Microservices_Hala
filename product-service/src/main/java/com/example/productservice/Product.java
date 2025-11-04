package com.example.productservice;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Product {
    @Id
    private int productId;

    @NotBlank(message = "Le nom du produit est obligatoire")
    private String name;

    @Min(value = 0, message = "Le poids ne peut pas être négatif")
    @Max(value = 100, message = "Le poids ne peut pas dépasser 100 kg")
    private int weight;

    // Getters & Setters
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
}
