package com.example.order.service;
import com.example.order.domain.Order; import com.example.order.domain.enums.OrderStatus; import java.time.*; import java.util.Random; import java.util.concurrent.*;
public class OrderProcessor {
  private final ExecutorService executor; private final Clock clock; private final Random random = new Random();
  public OrderProcessor(ExecutorService executor, Clock clock){ this.executor=executor; this.clock=clock; }
  public void processAsync(Order order, java.util.function.Consumer<Order> onUpdate){
    executor.submit(() -> {
      var now = Instant.now(clock);
      var accepted = order.withStatus(OrderStatus.ACCEPTED, now); onUpdate.accept(accepted);
      try { Thread.sleep(200 + random.nextInt(500)); } catch (InterruptedException ignored) {}
      boolean success = random.nextDouble() < 0.9; var finalState = accepted.withStatus(success? OrderStatus.FILLED: OrderStatus.REJECTED, Instant.now(clock)); onUpdate.accept(finalState);
    });
  }
}
