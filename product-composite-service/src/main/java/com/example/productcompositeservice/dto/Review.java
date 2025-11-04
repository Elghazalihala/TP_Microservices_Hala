package com.example.productcompositeservice.dto;

import lombok.Data;

@Data
public class Review {
    private Long reviewId;
    private Long productId;
    private String author;
    private String subject;
    private String content;
}
