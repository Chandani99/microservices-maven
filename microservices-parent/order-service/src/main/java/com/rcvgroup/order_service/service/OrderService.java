package com.rcvgroup.order_service.service;

import com.rcvgroup.order_service.dtos.OrderItemDTO;
import com.rcvgroup.order_service.dtos.OrderRequest;
import com.rcvgroup.order_service.dtos.OrderResponse;
import com.rcvgroup.order_service.entity.Order;
import com.rcvgroup.order_service.entity.OrderItems;
import com.rcvgroup.order_service.repository.OrderItemsRepository;
import com.rcvgroup.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemsRepository orderItemsRepository;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository orderRepository, OrderItemsRepository orderItemsRepository, RestTemplate restTemplate) {
        this.orderRepository = orderRepository;
        this.orderItemsRepository = orderItemsRepository;
        this.restTemplate = restTemplate;
    }

    public String addOrder(OrderRequest orderRequest){
        List<OrderItems> orderItems = orderRequest.getOrderItemDTOList()
                .stream().map(this::mapToOrderItem)
                .toList();
        Order order = Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .orderItems(orderItems)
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

    private OrderItems mapToOrderItem(OrderItemDTO orderItemDTO) {
        OrderItems orderItems = OrderItems.builder()
                .id(orderItemDTO.getId())
                .price(orderItemDTO.getPrice())
                .skuCode(orderItemDTO.getSkuCode())
                .quantity(orderItemDTO.getQuantity())
                .build();

        return orderItems;
    }

    private OrderItemDTO mapToOrderItemDto(OrderItems orderItem) {
        OrderItemDTO orderItemDto = OrderItemDTO.builder()
                .id(orderItem.getId())
                .price(orderItem.getPrice())
                .skuCode(orderItem.getSkuCode())
                .quantity(orderItem.getQuantity())
                .build();

        return orderItemDto;
    }

    private OrderResponse mapToOrderResponse(Order order){
        List<OrderItemDTO> orderItemDtos = order.getOrderItems()
                .stream()
                .map(this::mapToOrderItemDto)
                .toList();
        OrderResponse orderResponse = OrderResponse.builder()
                .orderNumber(order.getOrderNumber())
                .orderItemDTOList(orderItemDtos)
                .build();

        return orderResponse;

    }
}
