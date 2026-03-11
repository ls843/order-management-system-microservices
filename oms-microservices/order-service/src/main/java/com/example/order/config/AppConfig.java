package com.example.order.config;

import com.example.order.repository.*;
import com.example.order.service.*;
import org.springframework.context.annotation.*;
import java.time.Clock;
import java.util.concurrent.*;

@Configuration
public class AppConfig {
  @Bean
  public Clock clock(){ return Clock.systemUTC(); }

  @Bean(destroyMethod="shutdown")
  public ExecutorService executor(){
    return Executors.newFixedThreadPool(Math.max(4, Runtime.getRuntime().availableProcessors()));
  }

  @Bean
  public OrderRepository orderRepository(){ return new InMemoryOrderRepository(); }

  @Bean
  public OrderProcessor orderProcessor(ExecutorService ex, Clock clock){
    return new OrderProcessor(ex, clock);
  }

  @Bean
  public OrderService orderService(OrderRepository repo, OrderProcessor proc, Clock clock){
    return new OrderServiceImpl(repo, proc, clock);
  }
}
