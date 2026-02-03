package com.orderSystem.order.dto;

import com.orderSystem.order.domain.OrderStatus;

public class UpdateStatusRequest {

    private OrderStatus status;

    public OrderStatus getStatus() {
        return status;
    }
}
