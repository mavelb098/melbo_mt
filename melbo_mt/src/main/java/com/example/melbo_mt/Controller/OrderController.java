package com.example.melbo_mt.Controller;

import com.example.m_mt.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/orders")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<ArrayList<String>> getOrders() {
        ArrayList<String> orders = orderService.listOrders();
        return ResponseEntity.ok(orders);
    }
}
