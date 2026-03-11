package com.example.order.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record OrderItemRequest(@NotBlank String sku, @NotBlank String name, @Min(1) int quantity, @NotNull @DecimalMin("0.0") BigDecimal price) {}
