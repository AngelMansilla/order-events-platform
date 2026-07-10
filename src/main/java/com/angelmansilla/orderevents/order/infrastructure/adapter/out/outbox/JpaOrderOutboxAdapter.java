package com.angelmansilla.orderevents.order.infrastructure.adapter.out.outbox;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import com.angelmansilla.orderevents.order.application.port.out.OrderOutboxPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class JpaOrderOutboxAdapter implements OrderOutboxPort {

    private static final String ORDER_CREATED_EVENT_TYPE = "OrderCreatedEvent";

    private final SpringDataJpaOutboxEventRepository repository;
    private final ObjectMapper objectMapper;

    public JpaOrderOutboxAdapter(
            SpringDataJpaOutboxEventRepository repository,
            ObjectMapper objectMapper
    ) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void save(OrderCreatedEvent event) {
        try {
            String payload = objectMapper.writeValueAsString(event);

            OutboxEvent outboxEvent = OutboxEvent.create(
                    event.orderId(),
                    ORDER_CREATED_EVENT_TYPE,
                    payload,
                    event.createdAt()
            );

            repository.save(outboxEvent);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Could not serialize order created event", exception);
        }
    }
}