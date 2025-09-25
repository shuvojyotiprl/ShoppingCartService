package com.shuvo.ms.order.repository;


import com.shuvo.ms.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
