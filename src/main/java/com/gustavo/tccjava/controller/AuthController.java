package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.request.LoginRequest;
import com.gustavo.tccjava.dto.response.LoginResponse;
import com.gustavo.tccjava.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Autenticação")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @Operation(summary = "Realiza login")
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody @Valid LoginRequest request
    ) {

        return service.login(request);
    }
}
