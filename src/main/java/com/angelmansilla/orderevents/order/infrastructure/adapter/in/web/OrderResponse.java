package com.angelmansilla.orderevents.order.infrastructure.adapter.in.web;

import com.angelmansilla.orderevents.order.domain.model.Order;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;

import java.time.Instant;
import java.util.UUID;

record OrderResponse(
        UUID id,
        UUID customerId,
        OrderStatus status,
        Instant createdAt
) {
    static OrderResponse fromDomain(Order order) {
        return new OrderResponse(
                order.id(),
                order.customerId(),
                order.status(),
                order.createdAt()
        );
    }
}