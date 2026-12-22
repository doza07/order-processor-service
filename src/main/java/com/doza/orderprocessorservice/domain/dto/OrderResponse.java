package com.doza.orderprocessorservice.domain.dto;

import com.doza.orderprocessorservice.domain.Order;
import com.doza.orderprocessorservice.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        OrderStatus status,
        BigDecimal amount,
        Instant createdAt
) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getStatus(),
                order.getAmount(),
                order.getCreatedAt()
        );
    }
}
