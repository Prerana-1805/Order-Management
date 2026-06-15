package com.example.ordermanagement.service;

import com.example.ordermanagement.model.Order;
import com.example.ordermanagement.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    // Link the repository to this service
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // This saves a new order to the database
    public Order createOrder(Order order) {
        // Crucial Step: Make sure every item knows which order it belongs to before saving
        if (order.getItems() != null) {
            order.getItems().forEach(item -> item.setOrder(order));
        }
        return orderRepository.save(order);
    }

    // Fulfills task: Pagination and Sorting 
    public Page<Order> getAllOrders(int page, int size, String sortBy, String direction) {
        // Decide whether to sort upwards (ASC) or downwards (DESC)
        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name()) 
                ? Sort.by(sortBy).ascending() 
                : Sort.by(sortBy).descending();
        
        // Build the pagination rules (Which page to view, how many records to show, and how to sort them)
        Pageable pageable = PageRequest.of(page, size, sort);
        
        // Find and return only that specific page of data from the database
        return orderRepository.findAll(pageable);
    }
}