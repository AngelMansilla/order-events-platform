package com.angelmansilla.orderevents.order.infrastructure.adapter.in.web;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

record CreateOrderRequest(
        @NotNull UUID customerId
) {
}