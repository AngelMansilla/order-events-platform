package com.angelmansilla.orderevents.order.infrastructure.adapter.out.readmodel;

import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Document(collection = "order_read_models")
public record OrderReadModelDocument(
        @Id UUID id,
        UUID customerId,
        OrderStatus status,
        Instant createdAt
) {
}