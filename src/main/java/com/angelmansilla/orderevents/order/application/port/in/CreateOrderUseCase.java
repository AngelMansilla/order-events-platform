package com.angelmansilla.orderevents.order.application.port.in;

import com.angelmansilla.orderevents.order.domain.model.Order;

import java.util.UUID;

public interface CreateOrderUseCase {
    Order create(UUID customerId);
}