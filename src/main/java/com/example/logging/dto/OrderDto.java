package com.example.logging.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class OrderDto {

    private Long orderId;
    private String username;
    private String productId;
    private String quantity;
    private String deliveryAddress;
    private String paymentMode;
    private double amount;
}
