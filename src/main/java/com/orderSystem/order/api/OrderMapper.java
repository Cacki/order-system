package com.orderSystem.order.api;

import com.orderSystem.order.domain.Order;
import com.orderSystem.order.dto.OrderResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderResponseDto toDto(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setId(order.getId());
        dto.setStatus(order.getStatus());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setUserId(order.getUser().getId());
        return dto;
    }

    public List<OrderResponseDto> toDto(List<Order> orders) {
        return orders.stream()
                .map(this::toDto)
                .toList();
    }
}
