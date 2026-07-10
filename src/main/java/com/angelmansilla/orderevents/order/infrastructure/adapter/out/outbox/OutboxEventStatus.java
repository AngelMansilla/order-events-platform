package com.angelmansilla.orderevents.order.infrastructure.adapter.out.outbox;

public enum OutboxEventStatus {
    PENDING,
    PUBLISHED,
    FAILED
}