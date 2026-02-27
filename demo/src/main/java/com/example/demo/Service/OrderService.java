package com.example.demo.Service;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request, String username);

    List<OrderResponse> getOrdersByUser(String username);

    OrderResponse getOrderById(Long id, String username);

    OrderResponse updateOrder(Long id, OrderRequest request, String username);

    void deleteOrder(Long id, String username);
}