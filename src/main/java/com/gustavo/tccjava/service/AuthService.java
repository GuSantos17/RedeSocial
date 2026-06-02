package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.request.LoginRequest;
import com.gustavo.tccjava.dto.response.LoginResponse;
import com.gustavo.tccjava.entity.User;
import com.gustavo.tccjava.exception.BusinessException;
import com.gustavo.tccjava.repository.UserRepository;
import com.gustavo.tccjava.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {

        User user = repository.findByEmail(request.email())
                .orElseThrow(() ->
                        new BusinessException("Usuário ou senha inválidos")
                );

        boolean passwordMatches = passwordEncoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new BusinessException("Usuário ou senha inválidos");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(token);
    }
}
