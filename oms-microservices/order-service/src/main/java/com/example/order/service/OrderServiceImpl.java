package com.example.order.service;
import com.example.order.domain.*; import com.example.order.domain.enums.OrderStatus; import com.example.order.dto.PlaceOrderRequest; import com.example.order.repository.OrderRepository; import java.math.BigDecimal; import java.time.*; import java.util.*; import java.util.UUID;
public class OrderServiceImpl implements OrderService {
  private final OrderRepository repo; private final OrderProcessor processor; private final Clock clock;
  public OrderServiceImpl(OrderRepository repo, OrderProcessor processor, Clock clock){ this.repo=repo; this.processor=processor; this.clock=clock; }
  public Order place(PlaceOrderRequest req){
    var items = req.items().stream().map(i -> new OrderItem(i.sku(), i.name(), i.quantity(), i.price())).toList();
    var total = items.stream().map(OrderItem::lineAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    var now = Instant.now(clock);
    var order = new Order(java.util.UUID.randomUUID(), req.customerId(), req.side(), items, total, OrderStatus.NEW, now, now, 0);
    repo.save(order);
    processor.processAsync(order, updated -> repo.save(updated));
    return order;
  }
  public Order get(UUID id){ return repo.findById(id).orElseThrow(() -> new RuntimeException("Order not found")); }
  public java.util.List<Order> list(){ return repo.findAll(); }
  public Order cancel(UUID id){ var cur = get(id); if(cur.status()==OrderStatus.FILLED || cur.status()==OrderStatus.CANCELLED) throw new RuntimeException("Cannot cancel in status: "+cur.status()); var c = cur.withStatus(OrderStatus.CANCELLED, Instant.now(clock)); repo.save(c); return c; }
}
