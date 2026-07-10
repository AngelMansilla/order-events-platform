package com.angelmansilla.orderevents.order.application.port.out;

import com.angelmansilla.orderevents.order.application.event.OrderCreatedEvent;

public interface OrderOutboxPort {

    void save(OrderCreatedEvent event);
}