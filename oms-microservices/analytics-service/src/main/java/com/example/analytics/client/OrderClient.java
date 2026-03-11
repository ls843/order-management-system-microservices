package com.example.analytics.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import java.util.List;

@FeignClient(name = "order-service", path = "/api/v1/orders")
public interface OrderClient {
  @GetMapping
  List<OrderDto> list(@RequestHeader("Authorization") String bearer);

  record OrderItemDto(String sku, String name, int quantity, java.math.BigDecimal price, java.math.BigDecimal lineAmount){}
  record OrderDto(java.util.UUID id, String customerId, String side, java.util.List<OrderItemDto> items, java.math.BigDecimal totalAmount, String status, java.time.Instant createdAt, java.time.Instant updatedAt, long version) {}
}
