package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GetOrderByIdServiceTest {
    private static final Instant CREATED_AT = Instant.parse("2026-05-07T10:00:00Z");
    private final FakeOrderRepositoryPort orderRepositoryPort = new FakeOrderRepositoryPort();
    private final GetOrderByIdService getOrderByIdService = new GetOrderByIdService(orderRepositoryPort);

    @Test
    void shouldFindOrderById() {
        UUID orderId = UUID.randomUUID();
        Order order = Order.create(orderId, UUID.randomUUID(), CREATED_AT);
        orderRepositoryPort.save(order);
        Optional<Order> foundOrder = getOrderByIdService.getById(orderId);
        assertThat(foundOrder).containsSame(order);
    }

    @Test
    void shouldReturnEmptyWhenOrderDoesNotExist() {
        Optional<Order> foundOrder = getOrderByIdService.getById(UUID.randomUUID());
        assertThat(foundOrder).isEmpty();
    }

    @Test
    void shouldNotSearchOrderWithoutId() {
        assertThatThrownBy(() -> getOrderByIdService.getById(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("id must not be null");
    }

    private static class FakeOrderRepositoryPort implements OrderRepositoryPort {
        private final Map<UUID, Order> orders = new HashMap<>();

        @Override
        public Order save(Order order) {
            orders.put(order.id(), order);
            return order;
        }

        @Override
        public Optional<Order> findById(UUID id) {
            return Optional.ofNullable(orders.get(id));
        }
    }
}