package com.rcvgroup.order_service.service;

import com.rcvgroup.order_service.dtos.OrderRequest;
import com.rcvgroup.order_service.dtos.OrderResponse;
import com.rcvgroup.order_service.entity.Order;
import com.rcvgroup.order_service.repository.OrderItemsRepository;
import com.rcvgroup.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemsRepository orderItemsRepository;

    public OrderService(OrderRepository orderRepository, OrderItemsRepository orderItemsRepository) {
        this.orderRepository = orderRepository;
        this.orderItemsRepository = orderItemsRepository;
    }

    public String addOrder(OrderRequest orderRequest){
        Order order = Order.builder()
                .orderNumber(orderRequest.getOrderNumber())
                .orderItems(orderRequest.getOrderItems())
                .build();
        orderRepository.save(order);
        return "order saved successfully";
    }

    public List<OrderResponse> getAllOrders() {

        List<OrderResponse> orders = orderRepository.findAll().stream()
                .map(order -> mapToOrderResponse(order))
                .collect(Collectors.toList());

        return orders;

    }

    private OrderResponse mapToOrderResponse(Order order) {
        OrderResponse orderResponse = OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .orderItems(order.getOrderItems())
                .build();

        return orderResponse;
    }
}
