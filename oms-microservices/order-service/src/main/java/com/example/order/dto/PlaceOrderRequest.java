package com.example.order.dto;

import com.example.order.domain.enums.OrderSide;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import java.util.List;

public record PlaceOrderRequest(@NotBlank String customerId, @NotNull OrderSide side, @NotEmpty List<@Valid OrderItemRequest> items) {}
