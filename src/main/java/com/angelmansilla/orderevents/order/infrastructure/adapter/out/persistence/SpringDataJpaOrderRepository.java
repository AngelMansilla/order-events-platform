package com.angelmansilla.orderevents.order.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface SpringDataJpaOrderRepository extends JpaRepository<JpaOrderEntity, UUID> {
}