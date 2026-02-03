package com.orderSystem.user.domain;

import com.orderSystem.common.exception.UserAlreadyExistsException;
import com.orderSystem.common.exception.UserNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    UserRepository repository;
    @InjectMocks
    UserService service;

    @Test
    void shouldRegisterUser() {
        // given
        when(repository.findByEmail("test@test.com"))
                .thenReturn(Optional.empty());

        when(repository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // when
        User user = service.registerUser("test@test.com", "secret");

        // then
        assertThat(user.getEmail()).isEqualTo("test@test.com");
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        // given
        when(repository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(new User("test@test.com", "pass")));

        // when / then
        assertThatThrownBy(() ->
                service.registerUser("test@test.com", "secret")
        ).isInstanceOf(UserAlreadyExistsException.class);
    }

    @Test
    void shouldUpdateUserEmail() {
        // given
        User existingUser = new User("old@test.com", "pass");
        ReflectionTestUtils.setField(existingUser, "id", 1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(existingUser));

        when(repository.findByEmail("new@test.com"))
                .thenReturn(Optional.empty());

        // when
        User updatedUser = service.updateUserEmail(1L, "new@test.com");

        // then
        assertThat(updatedUser.getEmail()).isEqualTo("new@test.com");
    }

    @Test
    void shouldThrowExceptionWhenUpdatingToExistingEmail() {
        // given
        User user = new User("old@test.com", "pass");
        ReflectionTestUtils.setField(user, "id", 1L);

        User otherUser = new User("existing@test.com", "pass");
        ReflectionTestUtils.setField(otherUser, "id", 2L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(user));

        when(repository.findByEmail("existing@test.com"))
                .thenReturn(Optional.of(otherUser));

        // when / then
        assertThatThrownBy(() ->
                service.updateUserEmail(1L, "existing@test.com")
        ).isInstanceOf(UserAlreadyExistsException.class);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // given
        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        // when / then
        assertThatThrownBy(() ->
                service.updateUserEmail(1L, "new@test.com")
        ).isInstanceOf(UserNotFoundException.class);
    }
}
