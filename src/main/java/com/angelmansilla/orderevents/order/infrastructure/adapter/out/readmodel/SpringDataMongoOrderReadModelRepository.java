package com.angelmansilla.orderevents.order.infrastructure.adapter.out.readmodel;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

interface SpringDataMongoOrderReadModelRepository extends MongoRepository<OrderReadModelDocument, UUID> {
}