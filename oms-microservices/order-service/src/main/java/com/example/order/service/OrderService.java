package com.example.order.service;
import com.example.order.domain.Order; import com.example.order.dto.PlaceOrderRequest; import java.util.*; import java.util.UUID;
public interface OrderService { Order place(PlaceOrderRequest req); Order get(UUID id); java.util.List<Order> list(); Order cancel(UUID id); }
