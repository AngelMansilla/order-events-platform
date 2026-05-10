package com.angelmansilla.orderevents.order.application.port.out;

import com.angelmansilla.orderevents.order.domain.model.Order;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepositoryPort {
    Order save(Order order);

    Optional<Order> findById(UUID id);
}