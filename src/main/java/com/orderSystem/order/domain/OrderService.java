package com.orderSystem.order.domain;

import com.orderSystem.common.exception.OrderNotFoundException;
import com.orderSystem.common.exception.UserNotFoundException;
import com.orderSystem.common.exception.WrongStatusException;
import com.orderSystem.order.api.OrderMapper;
import com.orderSystem.order.dto.OrderRequestDto;
import com.orderSystem.order.dto.OrderResponseDto;
import com.orderSystem.user.domain.User;
import com.orderSystem.user.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderMapper mapper;

    public OrderResponseDto createOrder(OrderRequestDto dto) {
        User user = fetchUserById(dto.getUserId());

        Order order = new Order();
        order.setUser(user);
        order.setTotalPrice(dto.getTotalPrice());
        order.setStatus(OrderStatus.NEW);
        order.setCreatedAt(LocalDateTime.now());

        return mapper.toDto(orderRepository.save(order));
    }

    public OrderResponseDto getOrderById(Long id) {
        return mapper.toDto(fetchOrderById(id));
    }

    public List<OrderResponseDto> getUserOrders(Long userId) {
        List<Order> orders = orderRepository.findByUserId(userId)
                .stream()
                .sorted(Comparator.comparing(Order::getCreatedAt).reversed())
                .toList();

        return mapper.toDto(orders);

    }

    @Transactional
    public OrderResponseDto changeStatus(Long id, OrderStatus status) {
        Order order = fetchOrderById(id);
        order.changeStatus(status);

        return mapper.toDto(order);
    }

    public OrderResponseDto deleteOrder(Long id) {
        Order order = fetchOrderById(id);
        if (order.getStatus().equals(OrderStatus.NEW)) {
            orderRepository.deleteById(id);
        } else {
            throw new WrongStatusException(id, order.getStatus());
        }
        return mapper.toDto(order);
    }

    //helper methods
    private User fetchUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    private Order fetchOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }
}
