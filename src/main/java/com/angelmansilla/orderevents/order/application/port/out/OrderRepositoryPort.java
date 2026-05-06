package com.angelmansilla.orderevents.order.application.port.out;

import com.angelmansilla.orderevents.order.domain.model.Order;

public interface OrderRepositoryPort {
    Order save(Order order);
}