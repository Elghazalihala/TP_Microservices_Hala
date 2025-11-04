package com.example.productcompositeservice.dto;

import lombok.Data;

@Data
public class Recommendation {
    private Long recommendationId;
    private Long productId;
    private String author;
    private String rate;
    private String content;
}
