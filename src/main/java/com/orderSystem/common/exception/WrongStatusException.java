package com.orderSystem.common.exception;

import com.orderSystem.order.domain.OrderStatus;

public class WrongStatusException extends RuntimeException {

    public WrongStatusException(Long id, OrderStatus status) {
        super("Order with id: '" + id + "' can't be deleted because it's in '" + status + "' state");
    }
}
