package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.application.port.in.CreateOrderUseCase;
import com.angelmansilla.orderevents.order.application.port.out.OrderEventPublisherPort;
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
    private final OrderEventPublisherPort orderEventPublisherPort;

    public CreateOrderService(Clock clock, OrderRepositoryPort orderRepositoryPort, OrderEventPublisherPort orderEventPublisherPort) {
        this.clock = Objects.requireNonNull(clock, "clock must not be null");
        this.orderRepositoryPort = Objects.requireNonNull(orderRepositoryPort, "orderRepositoryPort must not be null");
        this.orderEventPublisherPort = Objects.requireNonNull(orderEventPublisherPort, "orderEventPublisherPort must not be null");
    }

    @Override
    public Order create(UUID customerId) {
        Objects.requireNonNull(customerId, "customerId must not be null");

        Order order = Order.create(
                UUID.randomUUID(),
                customerId,
                Instant.now(clock)
        );

        Order savedOrder = orderRepositoryPort.save(order);

        orderEventPublisherPort.publish(OrderCreatedEvent.fromDomain(savedOrder));

        return savedOrder;
    }
}