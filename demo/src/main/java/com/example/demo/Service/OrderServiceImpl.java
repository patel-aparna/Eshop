package com.example.demo.Service;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.Entity.Order;
import com.example.demo.OrderRepository.OrderRepository;
import com.example.demo.Service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public OrderResponse createOrder(OrderRequest request, String username) {

        Order order = Order.builder()
                .productName(request.productName())
                .quantity(request.quantity())
                .price(request.price())
                .username(username)
                .build();

        Order saved = orderRepository.save(order);
        return mapToResponse(saved);
    }

    @Override
    public List<OrderResponse> getOrdersByUser(String username) {
        return orderRepository.findByUsername(username)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public OrderResponse getOrderById(Long id, String username) {

        Order order = orderRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return mapToResponse(order);
    }

    @Override
    public OrderResponse updateOrder(Long id, OrderRequest request, String username) {

        Order order = orderRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setProductName(request.productName());
        order.setQuantity(request.quantity());
        order.setPrice(request.price());

        return mapToResponse(orderRepository.save(order));
    }

    @Override
    public void deleteOrder(Long id, String username) {

        Order order = orderRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        orderRepository.delete(order);
    }

    private OrderResponse mapToResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getUsername()
        );
    }
}