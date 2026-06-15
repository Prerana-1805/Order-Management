package com.example.ordermanagement.repository;

import com.example.ordermanagement.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// JpaRepository gives us built-in instructions like save(), findById(), and pagination methods automatically!
public interface OrderRepository extends JpaRepository<Order, Long> {
}