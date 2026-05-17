package com.angelmansilla.orderevents.order.infrastructure.adapter.out.messaging;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.Instant;
import java.util.UUID;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class KafkaOrderEventPublisherAdapterTest {
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate = mock(KafkaTemplate.class);
    private final KafkaOrderEventPublisherAdapter adapter =
            new KafkaOrderEventPublisherAdapter(kafkaTemplate, "order-created");

    @Test
    void shouldPublishOrderCreatedEventToKafka() {
        UUID orderId = UUID.randomUUID();
        OrderCreatedEvent event = new OrderCreatedEvent(
                orderId,
                UUID.randomUUID(),
                OrderStatus.CREATED,
                Instant.parse("2026-05-03T10:00:00Z")
        );
        adapter.publish(event);
        verify(kafkaTemplate).send("order-created", orderId.toString(), event);
    }
}