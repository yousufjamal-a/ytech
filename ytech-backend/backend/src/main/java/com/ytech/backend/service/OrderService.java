package com.ytech.backend.service;

import java.math.BigDecimal;

import com.ytech.backend.dto.response.OrderItemResponse;
import com.ytech.backend.dto.response.OrderResponse;
import com.ytech.backend.entity.CustomerOrder;
import com.ytech.backend.entity.OrderItem;
import com.ytech.backend.repository.OrderItemRepository;
import com.ytech.backend.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository,
            OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    // =========================
    // GET ALL ORDERS (ADMIN)
    // =========================
    public List<OrderResponse> getAllOrders() {
        List<CustomerOrder> orders
                = orderRepository.findAllByOrderByCreatedAtDesc();

        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    // =========================
    // GET ORDERS BY USER
    // =========================
    public List<OrderResponse> getOrdersByUserId(Long userId) {
        List<CustomerOrder> orders
                = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);

        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    // =========================
    // GET ORDER BY ID
    // =========================
    public OrderResponse getOrderById(Long orderId) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(()
                        -> new RuntimeException("Order not found with id: " + orderId));

        return mapToOrderResponse(order);
    }

    // =========================
    // GET ORDERS BY STATUS
    // =========================
    public List<OrderResponse> getOrdersByStatus(String status) {
        List<CustomerOrder> orders
                = orderRepository.findByStatusOrderByCreatedAtDesc(status);

        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    // =========================
    // GET ORDERS BY USER + STATUS
    // =========================
    public List<OrderResponse> getOrdersByUserIdAndStatus(Long userId, String status) {
        List<CustomerOrder> orders
                = orderRepository.findByUserIdAndStatusOrderByCreatedAtDesc(userId, status);

        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    // =========================
    // MAP ORDER → DTO
    // =========================
    private OrderResponse mapToOrderResponse(CustomerOrder order) {

        List<OrderItem> orderItems
                = orderItemRepository.findByOrderId(order.getId());

        List<OrderItemResponse> itemResponses = orderItems.stream()
                .map(this::mapToOrderItemResponse)
                .collect(Collectors.toList());

        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setUserId(order.getUser() != null ? order.getUser().getId() : null);
        response.setUsername(order.getUser() != null ? order.getUser().getUsername() : null);
        response.setUserEmail(order.getUser() != null ? order.getUser().getEmail() : null);
        response.setTotalPrice(order.getTotalPrice());
        response.setStatus(order.getStatus());
        response.setCreatedAt(order.getCreatedAt());
        response.setItems(itemResponses);
        response.setItemCount(itemResponses.size());

        return response;
    }

    // =========================
    // MAP ORDER ITEM → DTO
    // =========================
    private OrderItemResponse mapToOrderItemResponse(OrderItem item) {

        BigDecimal subtotal
                = item.getPrice() != null && item.getQuantity() != null
                ? item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
                : BigDecimal.ZERO;

        OrderItemResponse response = new OrderItemResponse();
        response.setId(item.getId());
        response.setProductId(
                item.getProduct() != null ? item.getProduct().getId() : null
        );
        response.setProductName(
                item.getProduct() != null ? item.getProduct().getName() : null
        );
        response.setProductImage(
                item.getProduct() != null ? item.getProduct().getImageUrl() : null
        );
        response.setQuantity(item.getQuantity());
        response.setPrice(item.getPrice());
        response.setSubtotal(subtotal);

        return response;
    }
}
