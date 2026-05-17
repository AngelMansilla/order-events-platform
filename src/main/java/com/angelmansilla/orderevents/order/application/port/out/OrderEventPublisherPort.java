package com.angelmansilla.orderevents.order.application.port.out;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;

public interface OrderEventPublisherPort {
    void publish(OrderCreatedEvent event);
}