package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.port.in.CreateOrderUseCase;
import com.angelmansilla.orderevents.order.domain.model.Order;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Service
public class CreateOrderService implements CreateOrderUseCase {

    private final Clock clock;

    public CreateOrderService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
    }

    @Override
    public Order create(UUID customerId) {
        Objects.requireNonNull(customerId, "customerId must not be null");
        return Order.create(
                UUID.randomUUID(),
                customerId,
                Instant.now(clock)
        );
    }
}