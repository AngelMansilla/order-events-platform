package com.angelmansilla.orderevents.order.infrastructure.adapter.out.readmodel;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MongoOrderReadModelProjectionAdapterTest {
    private final SpringDataMongoOrderReadModelRepository repository = mock(SpringDataMongoOrderReadModelRepository.class);
    private final MongoOrderReadModelProjectionAdapter adapter = new MongoOrderReadModelProjectionAdapter(repository);

    @Test
    void shouldProjectOrderCreatedEventToMongoReadModel() {
        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        Instant createdAt = Instant.parse("2026-05-03T10:00:00Z");
        OrderCreatedEvent event = new OrderCreatedEvent(
                orderId,
                customerId,
                OrderStatus.CREATED,
                createdAt
        );
        adapter.project(event);
        verify(repository).save(argThat(document ->
                document.id().equals(orderId)
                        && document.customerId().equals(customerId)
                        && document.status() == OrderStatus.CREATED
                        && document.createdAt().equals(createdAt)
        ));
    }
}