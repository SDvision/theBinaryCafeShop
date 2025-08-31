package com.theBinaryCafe.theBinaryCafeShop.repository;

import com.theBinaryCafe.theBinaryCafeShop.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findByUserIdOrderByCreatedAtDesc(String userId);
}
