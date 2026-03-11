package com.example.order.repository;

import com.example.order.domain.Order;
import java.util.*;
import java.util.UUID;

public interface OrderRepository {
    Order save(Order o);
    Optional<Order> findById(UUID id);
    java.util.List<Order> findAll();
    void deleteAll();
}
