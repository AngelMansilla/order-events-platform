package com.angelmansilla.orderevents.order.infrastructure.adapter.out.persistence;

import com.angelmansilla.orderevents.order.domain.model.Order;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class JpaOrderRepositoryAdapterTest {
    @Autowired
    private SpringDataJpaOrderRepository repository;

    @Test
    void shouldSaveOrder() {
        JpaOrderRepositoryAdapter adapter = new JpaOrderRepositoryAdapter(repository);

        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        Instant createdAt = Instant.parse("2026-05-07T10:00:00Z");

        Order order = Order.create(orderId, customerId, createdAt);

        Order savedOrder = adapter.save(order);

        assertThat(savedOrder).isSameAs(order);

        JpaOrderEntity savedEntity = repository.findById(orderId).orElseThrow();

        assertThat(savedEntity).extracting("id").isEqualTo(orderId);
        assertThat(savedEntity).extracting("customerId").isEqualTo(customerId);
        assertThat(savedEntity).extracting("status").isEqualTo(OrderStatus.CREATED);
        assertThat(savedEntity).extracting("createdAt").isEqualTo(createdAt);
    }
}