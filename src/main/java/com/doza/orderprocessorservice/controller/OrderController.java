package com.doza.orderprocessorservice.controller;

import com.doza.orderprocessorservice.domain.Order;
import com.doza.orderprocessorservice.domain.dto.CreateOrderRequest;
import com.doza.orderprocessorservice.domain.dto.OrderResponse;
import com.doza.orderprocessorservice.exeptions.OrderNotFoundException;
import com.doza.orderprocessorservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.getOrders()
                .stream()
                .map(OrderResponse::from)
                .toList();
    }

    @GetMapping(value = "/{id}")
    public OrderResponse getOrder(@PathVariable UUID id) {
        Order order = orderService.getOrder(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
        return OrderResponse.from(order);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(
              request.customerEmail(),
              request.customerPhone(),
              request.description(),
              request.amount(),
              request.channelType()
        );
    }
}
