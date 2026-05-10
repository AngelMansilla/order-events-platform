package com.angelmansilla.orderevents.order.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import com.angelmansilla.orderevents.order.domain.exception.OrderDomainException;

public class Order {
    private final UUID id;
    private final UUID customerId;
    private OrderStatus status;
    private final Instant createdAt;

    public static Order create(UUID id, UUID customerId, Instant createdAt) {
        return new Order(id, customerId, createdAt, OrderStatus.CREATED);
    }

    public static Order rehydrate(UUID id, UUID customerId, Instant createdAt, OrderStatus status) {
        return new Order(id, customerId, createdAt, status);
    }

    private Order(UUID id, UUID customerId, Instant createdAt, OrderStatus status) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.customerId = Objects.requireNonNull(customerId, "customerId must not be null");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
        this.status = Objects.requireNonNull(status, "status must not be null");
    }

    public UUID id() {
        return id;
    }

    public UUID customerId() {
        return customerId;
    }

    public OrderStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public void confirm() {
        if (status != OrderStatus.CREATED) {
            throw new OrderDomainException("Only created orders can be confirmed");
        }
        status = OrderStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == OrderStatus.CANCELLED) {
            throw new OrderDomainException("Order is already cancelled");
        }
        status = OrderStatus.CANCELLED;
    }
}