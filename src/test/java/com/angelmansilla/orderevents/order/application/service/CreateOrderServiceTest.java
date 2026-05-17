package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import org.junit.jupiter.api.Test;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.application.port.out.OrderEventPublisherPort;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CreateOrderServiceTest {
    private static final Instant NOW = Instant.parse("2026-05-03T10:00:00Z");

    private final Clock clock = Clock.fixed(NOW, ZoneOffset.UTC);
    private final FakeOrderRepositoryPort orderRepositoryPort = new FakeOrderRepositoryPort();
    private final FakeOrderEventPublisherPort orderEventPublisherPort = new FakeOrderEventPublisherPort();
    private final CreateOrderService createOrderService = new CreateOrderService(clock, orderRepositoryPort, orderEventPublisherPort);

    @Test
    void shouldCreateOrder() {
        UUID customerId = UUID.randomUUID();

        Order order = createOrderService.create(customerId);

        assertThat(order.id()).isNotNull();
        assertThat(order.customerId()).isEqualTo(customerId);
        assertThat(order.status()).isEqualTo(OrderStatus.CREATED);
        assertThat(order.createdAt()).isEqualTo(NOW);
    }

    @Test
    void shouldSaveCreatedOrder() {
        UUID customerId = UUID.randomUUID();

        Order order = createOrderService.create(customerId);

        assertThat(orderRepositoryPort.savedOrder).isSameAs(order);
    }

    @Test
    void shouldPublishOrderCreatedEvent() {
        UUID customerId = UUID.randomUUID();
        Order order = createOrderService.create(customerId);
        assertThat(orderEventPublisherPort.publishedEvent).isNotNull();
        assertThat(orderEventPublisherPort.publishedEvent.orderId()).isEqualTo(order.id());
        assertThat(orderEventPublisherPort.publishedEvent.customerId()).isEqualTo(order.customerId());
        assertThat(orderEventPublisherPort.publishedEvent.status()).isEqualTo(order.status());
        assertThat(orderEventPublisherPort.publishedEvent.createdAt()).isEqualTo(order.createdAt());
    }

    @Test
    void shouldNotCreateOrderWithoutCustomerId() {
        assertThatThrownBy(() -> createOrderService.create(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("customerId must not be null");
    }

    private static class FakeOrderRepositoryPort implements OrderRepositoryPort {
        private Order savedOrder;

        @Override
        public Order save(Order order) {
            this.savedOrder = order;
            return order;
        }

        @Override
        public Optional<Order> findById(UUID id) {
            return Optional.empty();
        }
    }

    private static class FakeOrderEventPublisherPort implements OrderEventPublisherPort {
        private OrderCreatedEvent publishedEvent;

        @Override
        public void publish(OrderCreatedEvent event) {
            this.publishedEvent = event;
        }
    }
}