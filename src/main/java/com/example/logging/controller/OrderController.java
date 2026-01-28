package com.example.logging.controller;

import com.example.logging.dto.OrderDto;
import com.example.logging.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order/")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("create")
    public ResponseEntity<?> createOrder(@RequestBody OrderDto orderDto) {
        return new ResponseEntity<>(orderService.placeOrder(orderDto), HttpStatus.OK);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<?> getOrder(@PathVariable Long orderId) {
        return new ResponseEntity<>(orderService.processOrder(orderId), HttpStatus.OK);
    }
}
