package com.angelmansilla.orderevents.order.application.service;

import com.angelmansilla.orderevents.order.application.port.in.GetOrderByIdUseCase;
import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class GetOrderByIdService implements GetOrderByIdUseCase {
    private final OrderRepositoryPort orderRepositoryPort;

    public GetOrderByIdService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = Objects.requireNonNull(orderRepositoryPort, "orderRepositoryPort must not be null");
    }

    @Override
    public Optional<Order> getById(UUID id) {
        Objects.requireNonNull(id, "id must not be null");
        return orderRepositoryPort.findById(id);
    }
}