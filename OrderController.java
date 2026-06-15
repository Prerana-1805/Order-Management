package com.example.ordermanagement.controller;

import com.example.ordermanagement.model.Order;
import com.example.ordermanagement.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders") // Sets the base web link to: http://localhost:8080/api/orders
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Endpoint to CREATE an Order
    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody Order order) {
        // @Valid triggers our validation rules. @RequestBody grabs incoming data.
        Order savedOrder = orderService.createOrder(order);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }

    // Endpoint to GET Orders using Pagination and Sorting
    @GetMapping
    public ResponseEntity<Page<Order>> getOrders(
            @RequestParam(defaultValue = "0") int page,          // Page number (starts at 0)
            @RequestParam(defaultValue = "10") int size,         // How many items on one page
            @RequestParam(defaultValue = "orderDate") String sortBy, // Sort by which column
            @RequestParam(defaultValue = "DESC") String direction   // Sort direction (ASC or DESC)
    ) {
        Page<Order> orders = orderService.getAllOrders(page, size, sortBy, direction);
        return ResponseEntity.ok(orders);
    }
}