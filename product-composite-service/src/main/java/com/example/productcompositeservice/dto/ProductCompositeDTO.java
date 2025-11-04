package com.example.productcompositeservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class ProductCompositeDTO {
    private Product product;
    private List<Review> reviews;
    private List<Recommendation> recommendations;
}
