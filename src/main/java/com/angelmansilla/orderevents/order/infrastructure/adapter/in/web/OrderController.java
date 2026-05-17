package com.angelmansilla.orderevents.order.infrastructure.adapter.in.web;

import com.angelmansilla.orderevents.order.application.port.in.CreateOrderUseCase;
import com.angelmansilla.orderevents.order.application.port.in.GetOrderByIdUseCase;
import com.angelmansilla.orderevents.order.domain.model.Order;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import org.springframework.web.server.ResponseStatusException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "Operations for creating and querying orders")
class OrderController {
    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderByIdUseCase getOrderByIdUseCase;

    OrderController(CreateOrderUseCase createOrderUseCase, GetOrderByIdUseCase getOrderByIdUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.getOrderByIdUseCase = getOrderByIdUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an order", description = "Creates a new order and publishes an OrderCreatedEvent to Kafka.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Order created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        Order order = createOrderUseCase.create(request.customerId());
        return OrderResponse.fromDomain(order);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Get an order by id", description = "Returns an existing order by its unique identifier.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Order found"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    OrderResponse getById(@PathVariable UUID id) {
        return getOrderByIdUseCase.getById(id)
                .map(OrderResponse::fromDomain)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}