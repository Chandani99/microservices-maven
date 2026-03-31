package com.rcvgroup.order_service.controller;

import com.rcvgroup.order_service.dtos.OrderRequest;
import com.rcvgroup.order_service.dtos.OrderResponse;
import com.rcvgroup.order_service.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/add-order")
    public ResponseEntity<String> addOrderHandle(@RequestBody OrderRequest orderRequest){
       String message = orderService.addOrder(orderRequest);
       return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/get-orders")
    public ResponseEntity<List<OrderResponse>> addOrderHandle(){
        List<OrderResponse> orders = orderService.getAllOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
}
