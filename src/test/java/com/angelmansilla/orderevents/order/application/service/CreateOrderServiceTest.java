package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.application.port.out.OrderOutboxPort;
import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import org.junit.jupiter.api.Test;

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
    private final FakeOrderOutboxPort orderOutboxPort = new FakeOrderOutboxPort();
    private final CreateOrderService createOrderService =
            new CreateOrderService(clock, orderRepositoryPort, orderOutboxPort);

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
    void shouldSaveOrderCreatedEventInOutbox() {
        UUID customerId = UUID.randomUUID();

        Order order = createOrderService.create(customerId);

        assertThat(orderOutboxPort.savedEvent).isNotNull();
        assertThat(orderOutboxPort.savedEvent.orderId()).isEqualTo(order.id());
        assertThat(orderOutboxPort.savedEvent.customerId()).isEqualTo(order.customerId());
        assertThat(orderOutboxPort.savedEvent.status()).isEqualTo(order.status());
        assertThat(orderOutboxPort.savedEvent.createdAt()).isEqualTo(order.createdAt());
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

    private static class FakeOrderOutboxPort implements OrderOutboxPort {
        private OrderCreatedEvent savedEvent;

        @Override
        public void save(OrderCreatedEvent event) {
            this.savedEvent = event;
        }
    }
}