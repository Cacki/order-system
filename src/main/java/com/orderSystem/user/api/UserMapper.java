package com.orderSystem.user.api;

import com.orderSystem.user.domain.User;
import com.orderSystem.user.dto.UserDTOResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    public UserDTOResponse toResponse(User user) {
        return new UserDTOResponse(
                user.getId(),
                user.getEmail()
        );
    }

    public List<UserDTOResponse> toResponse(List<User> users) {
        return users.stream()
                .map(this::toResponse)
                .toList();
    }
}
