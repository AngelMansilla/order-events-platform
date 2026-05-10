package com.angelmansilla.orderevents.order.infrastructure.adapter.out.persistence;

import com.angelmansilla.orderevents.order.domain.model.Order;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "orders")
class JpaOrderEntity {
    @Id
    private UUID id;
    private UUID customerId;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    private Instant createdAt;

    protected JpaOrderEntity() {
    }

    private JpaOrderEntity(UUID id, UUID customerId, OrderStatus status, Instant createdAt) {
        this.id = id;
        this.customerId = customerId;
        this.status = status;
        this.createdAt = createdAt;
    }

    static JpaOrderEntity fromDomain(Order order) {
        return new JpaOrderEntity(
                order.id(),
                order.customerId(),
                order.status(),
                order.createdAt()
        );
    }

    Order toDomain() {
        return Order.rehydrate(
                id,
                customerId,
                createdAt,
                status
        );
    }
}