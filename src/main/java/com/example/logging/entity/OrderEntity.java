package com.example.logging.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ORDER_DETAILS")
@Data
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private String userName;
    private String productId;
    private String quantity;
    private String deliveryAddress;
    private String paymentMode;
    private String status;
    private double amount;
}
