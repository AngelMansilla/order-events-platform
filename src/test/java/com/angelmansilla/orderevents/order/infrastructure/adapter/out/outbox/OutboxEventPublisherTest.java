package com.angelmansilla.orderevents.order.infrastructure.adapter.out.outbox;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.application.port.out.OrderEventPublisherPort;
import com.angelmansilla.orderevents.order.domain.model.OrderStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(OutboxEventPublisherTest.TestConfig.class)
class OutboxEventPublisherTest {

    @Autowired
    private SpringDataJpaOutboxEventRepository repository;

    @Autowired
    private OutboxEventPublisher publisher;

    @Autowired
    private CapturingOrderEventPublisherPort eventPublisherPort;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void publishesPendingOutboxEventsAndMarksThemAsPublished() throws Exception {
        UUID orderId = UUID.randomUUID();
        UUID customerId = UUID.randomUUID();
        Instant createdAt = Instant.parse("2026-01-01T09:00:00Z");

        OrderCreatedEvent event = new OrderCreatedEvent(
                orderId,
                customerId,
                OrderStatus.CREATED,
                createdAt
        );

        OutboxEvent outboxEvent = OutboxEvent.create(
                orderId,
                "OrderCreatedEvent",
                objectMapper.writeValueAsString(event),
                createdAt
        );

        repository.save(outboxEvent);

        publisher.publishPendingEvents();

        List<OutboxEvent> pendingEvents =
                repository.findTop20ByStatusOrderByCreatedAtAsc(OutboxEventStatus.PENDING);

        assertThat(eventPublisherPort.publishedEvents).containsExactly(event);
        assertThat(pendingEvents).isEmpty();

        OutboxEvent savedOutboxEvent = repository.findById(outboxEvent.getId()).orElseThrow();

        assertThat(savedOutboxEvent.getStatus()).isEqualTo(OutboxEventStatus.PUBLISHED);
        assertThat(savedOutboxEvent.getPublishedAt()).isEqualTo(Instant.parse("2026-01-01T10:00:00Z"));
    }

    static class TestConfig {

        @org.springframework.context.annotation.Bean
        OutboxEventPublisher outboxEventPublisher(
                SpringDataJpaOutboxEventRepository repository,
                CapturingOrderEventPublisherPort eventPublisherPort,
                ObjectMapper objectMapper,
                Clock clock
        ) {
            return new OutboxEventPublisher(
                    repository,
                    eventPublisherPort,
                    objectMapper,
                    clock
            );
        }

        @org.springframework.context.annotation.Bean
        CapturingOrderEventPublisherPort eventPublisherPort() {
            return new CapturingOrderEventPublisherPort();
        }

        @org.springframework.context.annotation.Bean
        ObjectMapper objectMapper() {
            return new ObjectMapper().findAndRegisterModules();
        }

        @org.springframework.context.annotation.Bean
        Clock clock() {
            return Clock.fixed(Instant.parse("2026-01-01T10:00:00Z"), ZoneOffset.UTC);
        }
    }

    static class CapturingOrderEventPublisherPort implements OrderEventPublisherPort {
        private final List<OrderCreatedEvent> publishedEvents = new ArrayList<>();

        @Override
        public void publish(OrderCreatedEvent event) {
            publishedEvents.add(event);
        }
    }
}