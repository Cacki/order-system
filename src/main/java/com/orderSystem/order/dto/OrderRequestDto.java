package com.orderSystem.order.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderRequestDto {
    @NotNull
    private Long userId;

    @NotNull
    private BigDecimal totalPrice;
}