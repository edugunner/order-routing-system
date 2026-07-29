// src/main/java/com/edugunner/fixgateway/repositories/OrderRepository.java
package com.edugunner.fixgateway.repositories;

import com.edugunner.fixgateway.domain.Order;
import com.edugunner.fixgateway.domain.OrderId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, OrderId> {
}