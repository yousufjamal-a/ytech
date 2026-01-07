package com.ytech.backend.controller;

import com.ytech.backend.dto.response.OrderResponse;
import com.ytech.backend.entity.CustomerOrder;
import com.ytech.backend.entity.OrderItem;
import com.ytech.backend.entity.Product;
import com.ytech.backend.entity.User;
import com.ytech.backend.repository.OrderItemRepository;
import com.ytech.backend.repository.OrderRepository;
import com.ytech.backend.repository.ProductRepository;
import com.ytech.backend.repository.UserRepository;
import com.ytech.backend.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderController(OrderService orderService,
                           OrderRepository orderRepository,
                           UserRepository userRepository,
                           ProductRepository productRepository,
                           OrderItemRepository orderItemRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponse>> getOrdersByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getOrdersByUserId(userId));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponse>> getOrdersByStatus(@PathVariable String status) {
        return ResponseEntity.ok(orderService.getOrdersByStatus(status.toUpperCase()));
    }

    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<OrderResponse>> getOrdersByUserAndStatus(@PathVariable Long userId,
                                                                        @PathVariable String status) {
        return ResponseEntity.ok(orderService.getOrdersByUserIdAndStatus(userId, status.toUpperCase()));
    }

    @PostMapping("/{userId}")
    public ResponseEntity<OrderResponse> createOrder(@PathVariable Long userId,
                                                     @RequestBody Map<Long, Integer> products) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        CustomerOrder order = new CustomerOrder();
        order.setUser(user);
        order.setStatus("PENDING");
        order = orderRepository.save(order);

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : products.entrySet()) {
            Long productId = entry.getKey();
            Integer quantity = entry.getValue();

            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);
            orderItem.setPrice(product.getPrice()); // product.getPrice() must now be BigDecimal
            orderItemRepository.save(orderItem);

            totalPrice = totalPrice.add(product.getPrice().multiply(BigDecimal.valueOf(quantity)));
        }

        order.setTotalPrice(totalPrice);
        orderRepository.save(order);

        return ResponseEntity.ok(orderService.getOrderById(order.getId()));
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderResponse> updateOrderStatus(@PathVariable Long orderId,
                                                           @RequestBody Map<String, String> body) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        String newStatus = body.get("status");
        if (newStatus != null) {
            order.setStatus(newStatus.toUpperCase());
            orderRepository.save(order);
        }

        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }
}
