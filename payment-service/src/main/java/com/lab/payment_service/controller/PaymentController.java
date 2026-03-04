package com.lab.payment_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private List<Map<String,Object>> payments = new ArrayList<>();
    private int id = 1;

    @GetMapping
    public List<Map<String,Object>> getPayments() {
        return payments;
    }

    @PostMapping("/process")
    public Map<String,Object> process(@RequestBody Map<String,Object> payment) {

        payment.put("id", id++);
        payment.put("status", "SUCCESS");

        payments.add(payment);

        return payment;
    }

}
