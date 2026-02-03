package com.orderSystem.order.dto;

import com.orderSystem.order.domain.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderResponseDto {
    private Long id;
    private OrderStatus status;
    private BigDecimal totalPrice;
    private Long userId;
}