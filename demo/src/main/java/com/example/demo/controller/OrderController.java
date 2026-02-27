package com.example.demo.controller;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final com.example.demo.Service.OrderService orderService;

    // Create new order
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody OrderRequest request,
            Authentication authentication) {

        String username = authentication.getName();
        OrderResponse response = orderService.createOrder(request, username);
        return ResponseEntity.ok(response);
    }

    // Get all orders for logged-in user
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getUserOrders(
            Authentication authentication) {

        String username = authentication.getName();
        return ResponseEntity.ok(orderService.getOrdersByUser(username));
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id,
            Authentication authentication) {

        String username = authentication.getName();
        return ResponseEntity.ok(orderService.getOrderById(id, username));
    }

    // Update order
    @PutMapping("/{id}")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable Long id,
            @RequestBody OrderRequest request,
            Authentication authentication) {

        String username = authentication.getName();
        return ResponseEntity.ok(orderService.updateOrder(id, request, username));
    }

    // Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable Long id,
            Authentication authentication) {

        String username = authentication.getName();
        orderService.deleteOrder(id, username);
        return ResponseEntity.noContent().build();
    }
}