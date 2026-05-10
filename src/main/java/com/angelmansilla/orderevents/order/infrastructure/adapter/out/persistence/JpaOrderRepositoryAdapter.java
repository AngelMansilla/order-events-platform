package com.angelmansilla.orderevents.order.infrastructure.adapter.out.persistence;

import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import org.springframework.stereotype.Repository;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
class JpaOrderRepositoryAdapter implements OrderRepositoryPort {
    private final SpringDataJpaOrderRepository repository;

    JpaOrderRepositoryAdapter(SpringDataJpaOrderRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
    }

    @Override
    public Order save(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        repository.save(JpaOrderEntity.fromDomain(order));
        return order;
    }

    @Override
    public Optional<Order> findById(UUID id) {
        Objects.requireNonNull(id, "id must not be null");
        return repository.findById(id)
                .map(JpaOrderEntity::toDomain);
    }
}