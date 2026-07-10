package com.angelmansilla.orderevents.order.infrastructure.adapter.out.outbox;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.application.port.out.OrderEventPublisherPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

@Component
class OutboxEventPublisher {

    private final SpringDataJpaOutboxEventRepository repository;
    private final OrderEventPublisherPort orderEventPublisherPort;
    private final ObjectMapper objectMapper;
    private final Clock clock;

    OutboxEventPublisher(
            SpringDataJpaOutboxEventRepository repository,
            OrderEventPublisherPort orderEventPublisherPort,
            ObjectMapper objectMapper,
            Clock clock
    ) {
        this.repository = repository;
        this.orderEventPublisherPort = orderEventPublisherPort;
        this.objectMapper = objectMapper;
        this.clock = clock;
    }

    @Scheduled(fixedDelay = 5000)
    @Transactional
    void publishPendingEvents() {
        List<OutboxEvent> pendingEvents =
                repository.findTop20ByStatusOrderByCreatedAtAsc(OutboxEventStatus.PENDING);

        for (OutboxEvent outboxEvent : pendingEvents) {
            publish(outboxEvent);
        }
    }

    private void publish(OutboxEvent outboxEvent) {
        try {
            OrderCreatedEvent event = objectMapper.readValue(
                    outboxEvent.getPayload(),
                    OrderCreatedEvent.class
            );

            orderEventPublisherPort.publish(event);

            outboxEvent.markAsPublished(Instant.now(clock));
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Could not deserialize outbox event payload", exception);
        }
    }
}