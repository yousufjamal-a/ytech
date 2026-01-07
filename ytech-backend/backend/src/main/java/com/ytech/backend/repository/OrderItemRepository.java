package com.ytech.backend.repository;

import com.ytech.backend.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Get all items inside one order
    List<OrderItem> findByOrderId(Long orderId);

    void deleteByProduct_NameIgnoreCase(String name);
}
