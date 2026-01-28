package com.example.logging.service;

import com.example.logging.entity.OrderEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {
    public boolean checkBalance(OrderEntity order) {
        return order.getAmount() < 5000;
    }

    public boolean processPayment(OrderEntity order) {

        for (int i = 1; i <= 3; i++) {
            log.info("Processing attempt:{} " , i);
            log.info("something");
        }

        if (order.getAmount() > 3000) {
            throw new RuntimeException("Payment gateway timeout");
        }

        return true;
    }
}
