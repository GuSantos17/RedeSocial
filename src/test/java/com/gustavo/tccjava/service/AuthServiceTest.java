package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.LoginRequest;
import com.gustavo.tccjava.dto.response.LoginResponse;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.UserRepository;
import com.gustavo.tccjava.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService service;

    @Test
    void shouldLoginSuccessfully() {

        LoginRequest request =
                new LoginRequest(
                        "teste@gmail.com",
                        "123456"
                );

        User user = User.builder()
                .email("teste@gmail.com")
                .password("senha-criptografada")
                .build();

        when(repository.findByEmail(request.email()))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                request.password(),
                user.getPassword()
        )).thenReturn(true);

        when(jwtService.generateToken(user.getEmail()))
                .thenReturn("token-jwt");

        LoginResponse response =
                service.login(request);

        assertEquals(
                "token-jwt",
                response.token()
        );
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {

        LoginRequest request =
                new LoginRequest(
                        "teste@gmail.com",
                        "123456"
                );

        when(repository.findByEmail(request.email()))
                .thenReturn(Optional.empty());

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.login(request)
                );

        assertEquals(
                "Usuário ou senha inválidos",
                exception.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsInvalid() {

        LoginRequest request =
                new LoginRequest(
                        "teste@gmail.com",
                        "123456"
                );

        User user = User.builder()
                .email("teste@gmail.com")
                .password("senha-criptografada")
                .build();

        when(repository.findByEmail(request.email()))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.matches(
                request.password(),
                user.getPassword()
        )).thenReturn(false);

        BusinessException exception =
                assertThrows(
                        BusinessException.class,
                        () -> service.login(request)
                );

        assertEquals(
                "Usuário ou senha inválidos",
                exception.getMessage()
        );
    }
}
