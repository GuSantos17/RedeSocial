package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.CreateUserRequest;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService service;

    @Test
    void shouldCreateUserSuccessfully() {

        CreateUserRequest request =
                new CreateUserRequest(
                        "Gustavo Henrique",
                        "gustavo@gmail.com",
                        "gustavo",
                        LocalDate.of(1995, 5, 10),
                        "123456",
                        null
                );

        when(repository.existsByEmail(request.email()))
                .thenReturn(false);

        when(passwordEncoder.encode(request.password()))
                .thenReturn("senha-criptografada");

        service.create(request);

        verify(repository, times(1))
                .save(any(User.class));
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {

        CreateUserRequest request =
                new CreateUserRequest(
                        "Gustavo Henrique",
                        "gustavo@gmail.com",
                        "gustavo",
                        LocalDate.of(1995, 5, 10),
                        "123456",
                        null
                );

        when(repository.existsByEmail(request.email()))
                .thenReturn(true);

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.create(request)
                );

        assertEquals(
                "Email already exists",
                exception.getMessage()
        );

        verify(repository, never())
                .save(any(User.class));
    }
}
