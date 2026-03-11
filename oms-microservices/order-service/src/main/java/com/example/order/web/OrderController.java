package com.example.order.web;
import com.example.order.dto.*; import com.example.order.service.OrderService; import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.*; import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
  private final OrderService service;
  public OrderController(OrderService service){ this.service=service; }
  @PostMapping public ResponseEntity<OrderResponse> place(@RequestBody @Valid PlaceOrderRequest req){ return ResponseEntity.ok(OrderMapper.toResponse(service.place(req))); }
  @GetMapping public ResponseEntity<java.util.List<OrderResponse>> list(){ return ResponseEntity.ok(service.list().stream().map(OrderMapper::toResponse).toList()); }
  @GetMapping("/{id}") public ResponseEntity<OrderResponse> get(@PathVariable UUID id){ return ResponseEntity.ok(OrderMapper.toResponse(service.get(id))); }
  @PostMapping("/{id}/cancel") public ResponseEntity<OrderResponse> cancel(@PathVariable UUID id){ return ResponseEntity.ok(OrderMapper.toResponse(service.cancel(id))); }
}
