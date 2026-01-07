package com.ytech.backend.repository;

import com.ytech.backend.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {

    // Get all orders for a specific user
    List<CustomerOrder> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Get all orders sorted by creation date (newest first)
    List<CustomerOrder> findAllByOrderByCreatedAtDesc();

    // Find orders by status
    List<CustomerOrder> findByStatusOrderByCreatedAtDesc(String status);

    // Find orders by user and status
    List<CustomerOrder> findByUserIdAndStatusOrderByCreatedAtDesc(Long userId, String status);
}