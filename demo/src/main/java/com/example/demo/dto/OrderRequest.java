package com.example.demo.dto;

public record OrderRequest(
        String productName,
        Integer quantity,
        Double price
) {}