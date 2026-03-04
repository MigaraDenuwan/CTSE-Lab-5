package com.lab.order_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private List<Map<String,Object>> orders = new ArrayList<>();
    private int id = 1;

    @GetMapping
    public List<Map<String,Object>> getOrders() {
        return orders;
    }

    @PostMapping
    public Map<String,Object> createOrder(@RequestBody Map<String,Object> order) {

        order.put("id", id++);
        order.put("status", "PENDING");

        orders.add(order);

        return order;
    }

}
