package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.port.in.CreateOrderUseCase;
import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Service
public class CreateOrderService implements CreateOrderUseCase {

    private final Clock clock;
    private final OrderRepositoryPort orderRepositoryPort;

    public CreateOrderService(Clock clock, OrderRepositoryPort orderRepositoryPort) {
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
        this.orderRepositoryPort = Objects.requireNonNull(orderRepositoryPort, "orderRepositoryPort must not be null");
    }

    @Override
    public Order create(UUID customerId) {
        Objects.requireNonNull(customerId, "customerId must not be null");

        Order order = Order.create(
                UUID.randomUUID(),
                customerId,
                Instant.now(clock)
        );

        return orderRepositoryPort.save(order);
    }
}