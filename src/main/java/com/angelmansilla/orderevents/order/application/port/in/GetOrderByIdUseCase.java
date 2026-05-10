package com.angelmansilla.orderevents.order.application.port.in;

import com.angelmansilla.orderevents.order.domain.model.Order;

import java.util.Optional;
import java.util.UUID;

public interface GetOrderByIdUseCase {
    Optional<Order> getById(UUID id);
}