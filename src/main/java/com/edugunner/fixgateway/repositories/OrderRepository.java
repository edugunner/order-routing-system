package com.edugunner.fixgateway.repositories;

import com.edugunner.fixgateway.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Order, Long> {
}
