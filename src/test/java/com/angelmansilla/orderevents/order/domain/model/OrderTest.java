package com.angelmansilla.orderevents.order.domain.model;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import com.angelmansilla.orderevents.order.domain.exception.OrderDomainException;

class OrderTest {
    @Test
    void shouldCreateOrderWithCreatedStatus() {
        Order order = newOrder();
        Assertions.assertThat(order.status()).isEqualTo(OrderStatus.CREATED);
    }

    @Test
    void shouldConfirmCreatedOrder() {
        Order order = newOrder();
        order.confirm();
        Assertions.assertThat(order.status()).isEqualTo(OrderStatus.CONFIRMED);
    }

    @Test
    void shouldCancelCreatedOrder() {
        Order order = newOrder();
        order.cancel();
        Assertions.assertThat(order.status()).isEqualTo(OrderStatus.CANCELLED);
    }

    @Test
    void shouldCancelConfirmedOrder() {
        Order order = newOrder();
        order.confirm();
        order.cancel();
        Assertions.assertThat(order.status()).isEqualTo(OrderStatus.CANCELLED);
    }

    @Test
    void shouldNotConfirmCancelledOrder() {
        Order order = newOrder();
        order.cancel();
        Assertions.assertThatThrownBy(order::confirm)
                .isInstanceOf(OrderDomainException.class)
                .hasMessage("Only created orders can be confirmed");
    }

    @Test
    void shouldNotConfirmAlreadyConfirmedOrder() {
        Order order = newOrder();
        order.confirm();
        Assertions.assertThatThrownBy(order::confirm)
                .isInstanceOf(OrderDomainException.class)
                .hasMessage("Only created orders can be confirmed");
    }

    @Test
    void shouldNotCancelAlreadyCancelledOrder() {
        Order order = newOrder();
        order.cancel();
        Assertions.assertThatThrownBy(order::cancel)
                .isInstanceOf(OrderDomainException.class)
                .hasMessage("Order is already cancelled");
    }

    private Order newOrder() {
        return new Order(
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now()
        );
    }
}