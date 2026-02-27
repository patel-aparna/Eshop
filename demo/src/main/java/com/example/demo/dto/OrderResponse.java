package com.example.demo.dto;

public record OrderResponse(
        Long id,
        String productName,
        Integer quantity,
        Double price,
        String username
) {}