package com.example.logging.service;

import com.example.logging.dto.OrderDto;
import com.example.logging.dto.OrderResponseDto;
import com.example.logging.entity.OrderEntity;
import com.example.logging.repo.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {
    // private Logger log = logFactory.getlog(OrderService.class);

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private PaymentService paymentService;

    ///
//Order created with order id =68 for userjohn //TRACE → DEBUG → INFO → WARN → ERROR → OFF
    public OrderDto placeOrder(OrderDto orderDto) {
        log.trace("order request received:{}", orderDto);
        if (orderDto.getUsername() == null || orderDto.getUsername().isBlank()) {
            log.warn("placing a order for guest user");
        }
        log.debug("creating order for user {}", orderDto.getUsername());
        OrderEntity entity = mapToEntity(orderDto);
        try {
            OrderEntity placedOrder = orderRepository.save(entity);
            log.info("Order created with order id ={} for user{}", placedOrder.getOrderId(), placedOrder.getUserName());
            Long orderId = placedOrder.getOrderId();
            orderDto.setOrderId(orderId);
        } catch (Exception e) {
            log.error("Error at the time placing the order{}", e.getMessage());
        }
        return orderDto;
    }

    private OrderEntity mapToEntity(OrderDto orderDto) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setDeliveryAddress(orderDto.getDeliveryAddress());
        orderEntity.setUserName(orderDto.getUsername());
        orderEntity.setQuantity(orderDto.getQuantity());
        orderEntity.setProductId(orderDto.getProductId());
        orderEntity.setPaymentMode(orderDto.getPaymentMode());
        orderEntity.setAmount(orderDto.getAmount());
        orderEntity.setStatus("CREATED");
        return orderEntity;
    }

    public OrderResponseDto processOrder(Long orderId) {

        validateOrder(orderId); // Step Into vs Step Over

        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));


        boolean paymentStatus = paymentService.checkBalance(order)
                && paymentService.processPayment(order);

        double finalAmount = calculateDiscount(order.getAmount());

        return new OrderResponseDto(orderId, paymentStatus, finalAmount);
    }

    private void validateOrder(Long orderId) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Invalid Order ID");
        }
    }

    private double calculateDiscount(double amount) {
        if (amount > 1000) {
            return amount * 0.9;
        }
        return amount;
    }
}

