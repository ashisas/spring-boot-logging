package com.example.logging.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponseDto {
    private Long orderId;
    private boolean paymentStatus;
    private double finalAmount;
}
