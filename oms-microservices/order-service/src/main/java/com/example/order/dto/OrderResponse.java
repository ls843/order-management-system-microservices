package com.example.order.dto;

import com.example.order.domain.enums.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

public record OrderResponse(UUID id, String customerId, OrderSide side, java.util.List<OrderItemResponse> items, BigDecimal totalAmount, OrderStatus status, Instant createdAt, Instant updatedAt, long version){
  public record OrderItemResponse(String sku, String name, int quantity, BigDecimal price, BigDecimal lineAmount){}
}
