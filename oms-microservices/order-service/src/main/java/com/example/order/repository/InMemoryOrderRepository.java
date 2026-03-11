package com.example.order.repository;

import com.example.order.domain.Order;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

public class InMemoryOrderRepository implements OrderRepository {
  private final ConcurrentHashMap<UUID, Order> store = new ConcurrentHashMap<>();

  public Order save(Order o){
    store.put(o.id(), o);
    return o;
  }

  public Optional<Order> findById(UUID id){ return Optional.ofNullable(store.get(id)); }

  public java.util.List<Order> findAll(){ return java.util.List.copyOf(store.values()); }

  public void deleteAll(){ store.clear(); }
}
