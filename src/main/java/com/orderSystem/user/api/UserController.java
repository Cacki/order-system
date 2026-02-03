package com.orderSystem.user.api;

import com.orderSystem.user.domain.User;
import com.orderSystem.user.domain.UserService;
import com.orderSystem.user.dto.UpdateUserEmailRequest;
import com.orderSystem.user.dto.UserDTORequest;
import com.orderSystem.user.dto.UserDTOResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping
    public ResponseEntity<UserDTOResponse> registerUser(
            @Valid @RequestBody UserDTORequest request) {

        User user = userService.registerUser(
                request.getEmail(),
                request.getPassword());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userMapper.toResponse(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTOResponse> getUserByID(@PathVariable Long id) {
        User user = userService.getUserByID(id);
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(userMapper.toResponse(user));
    }

    @GetMapping
    public ResponseEntity<List<UserDTOResponse>> getAllUsers() {
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(userMapper.toResponse(userService.getAllUsers()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserDTOResponse> deleteUser(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body(userMapper.toResponse(userService.deleteUser(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTOResponse> updateUserEmail(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserEmailRequest request
    ) {
        User user = userService.updateUserEmail(id, request.getEmail());

        return ResponseEntity.ok(userMapper.toResponse(user));
    }
}