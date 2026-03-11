package com.example.order.domain;

import com.example.order.domain.enums.OrderSide;
import com.example.order.domain.enums.OrderStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

public final class Order {
  private final UUID id;
  private final String customerId;
  private final OrderSide side;
  private final java.util.List<OrderItem> items;
  private final BigDecimal totalAmount;
  private final OrderStatus status;
  private final Instant createdAt;
  private final Instant updatedAt;
  private final long version;

  public Order(UUID id, String customerId, OrderSide side, java.util.List<OrderItem> items, BigDecimal totalAmount, OrderStatus status, Instant createdAt, Instant updatedAt, long version){
    this.id=id;
    this.customerId=customerId;
    this.side=side;
    this.items=java.util.List.copyOf(items);
    this.totalAmount=totalAmount;
    this.status=status;
    this.createdAt=createdAt;
    this.updatedAt=updatedAt;
    this.version=version;
  }

  public UUID id(){return id;}

  public String customerId(){return customerId;}

  public OrderSide side(){return side;}

  public java.util.List<OrderItem> items(){return items;}

  public BigDecimal totalAmount(){return totalAmount;}

  public OrderStatus status(){return status;}

  public Instant createdAt(){return createdAt;}

  public Instant updatedAt(){return updatedAt;}

  public long version(){return version;}

  public Order withStatus(OrderStatus s, Instant now){
    return new Order(id, customerId, side, items, totalAmount, s, createdAt, now, version+1);
  }
}
