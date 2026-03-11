package com.example.analytics.web;

import com.example.analytics.client.OrderClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {
  private final OrderClient orderClient;
  public AnalyticsController(OrderClient oc){ this.orderClient = oc; }

  @GetMapping("/summary")
  @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_VIEWER','ROLE_TRADER')")
  public ResponseEntity<Map<String,Object>> summary(@RequestHeader("Authorization") String bearer){
    var orders = orderClient.list(bearer);

    BigDecimal totalAmount = orders.stream().map(o -> o.totalAmount()).reduce(BigDecimal.ZERO, BigDecimal::add);

    Map<String, Long> buySellCount = orders.stream().collect(Collectors.groupingBy(OrderClient.OrderDto::side, Collectors.counting()));

    Map<String, BigDecimal> buySellAmount = orders.stream().collect(Collectors.groupingBy(OrderClient.OrderDto::side,
        Collectors.reducing(BigDecimal.ZERO, OrderClient.OrderDto::totalAmount, BigDecimal::add)));

    Map<String, Long> groupByStatus = orders.stream().collect(Collectors.groupingBy(OrderClient.OrderDto::status, Collectors.counting()));

    Map.Entry<String, BigDecimal> topCustomer = orders.stream().collect(Collectors.groupingBy(OrderClient.OrderDto::customerId,
        Collectors.reducing(BigDecimal.ZERO, OrderClient.OrderDto::totalAmount, BigDecimal::add)))
        .entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);

    return ResponseEntity.ok(Map.of(
        "totalAmount", totalAmount,
        "buySellCount", buySellCount,
        "buySellAmount", buySellAmount,
        "topCustomerByVolume", topCustomer,
        "groupByStatusCount", groupByStatus
    ));
  }
}
