package com.rcvgroup.order_service.repository;

import com.rcvgroup.order_service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public interface OrderRepository extends JpaRepository<Order, String> {
}
