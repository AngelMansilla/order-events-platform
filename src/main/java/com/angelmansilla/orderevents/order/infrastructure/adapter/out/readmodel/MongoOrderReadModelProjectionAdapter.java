package com.angelmansilla.orderevents.order.infrastructure.adapter.out.readmodel;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
class MongoOrderReadModelProjectionAdapter {
    private final SpringDataMongoOrderReadModelRepository repository;

    MongoOrderReadModelProjectionAdapter(SpringDataMongoOrderReadModelRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(
            topics = "${app.kafka.topics.order-created}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    void project(OrderCreatedEvent event) {
        OrderReadModelDocument document = new OrderReadModelDocument(
                event.orderId(),
                event.customerId(),
                event.status(),
                event.createdAt()
        );
        repository.save(document);
    }
}
