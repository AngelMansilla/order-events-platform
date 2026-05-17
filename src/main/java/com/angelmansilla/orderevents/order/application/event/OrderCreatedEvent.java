package com.angelmansilla.orderevents.order.application.event;

import com.angelmansilla.orderevents.order.domain.model.Order;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;

import java.time.Instant;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID orderId,
        UUID customerId,
        OrderStatus status,
        Instant createdAt
) {
    public static OrderCreatedEvent fromDomain(Order order) {
        return new OrderCreatedEvent(
                order.id(),
                order.customerId(),
                order.status(),
                order.createdAt()
        );
    }
}