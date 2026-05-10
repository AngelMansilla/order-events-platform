package com.angelmansilla.orderevents.order.infrastructure.adapter.in.web;

import com.angelmansilla.orderevents.order.application.port.in.CreateOrderUseCase;
import com.angelmansilla.orderevents.order.application.port.in.GetOrderByIdUseCase;
import com.angelmansilla.orderevents.order.domain.model.Order;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/orders")
class OrderController {
    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderByIdUseCase getOrderByIdUseCase;

    OrderController(CreateOrderUseCase createOrderUseCase, GetOrderByIdUseCase getOrderByIdUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrderByIdUseCase = getOrderByIdUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        Order order = createOrderUseCase.create(request.customerId());
        return OrderResponse.fromDomain(order);
    }
    @GetMapping("/{id}")
    OrderResponse getById(@PathVariable UUID id) {
        return getOrderByIdUseCase.getById(id)
                .map(OrderResponse::fromDomain)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}