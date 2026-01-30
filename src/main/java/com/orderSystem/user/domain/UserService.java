package com.orderSystem.user.domain;

import com.orderSystem.common.exception.UserAlreadyExistsException;
import com.orderSystem.common.exception.UserNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User registerUser(String email, String password) {

        userRepository.findByEmail(email)
                .ifPresent(user -> {
                    throw new UserAlreadyExistsException(email);
                });

        User user = new User(email, password);
        return userRepository.save(user);
    }

    public User getUserByID(Long id) {
        Optional<User> userById = userRepository.findById(id);
        if (userById.isEmpty()) {
            throw new UserNotFoundException(id);
        }

        return userById.get();
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User deleteUser(Long id) {
        User user = getUserByID(id);
        userRepository.deleteById(id);
        return user;
    }

    @Transactional
    public User updateUserEmail(Long userId, String newEmail) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        userRepository.findByEmail(newEmail)
                .filter(existing -> !existing.getId().equals(userId))
                .ifPresent(existing -> {
                    throw new UserAlreadyExistsException(newEmail);
                });

        user.changeEmail(newEmail);
        return user;
    }
}
