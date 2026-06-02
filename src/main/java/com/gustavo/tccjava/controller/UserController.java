package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.request.CreateUserRequest;
import com.gustavo.tccjava.dto.request.UpdateProfileRequest;
import com.gustavo.tccjava.dto.response.ProfileResponse;
import com.gustavo.tccjava.dto.response.UserResponse;
import com.gustavo.tccjava.dto.response.UserSearchResponse;
import com.gustavo.tccjava.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody CreateUserRequest createUserRequest) {
        userService.create(createUserRequest);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/me")
    public UserResponse me(
            Authentication authentication
    ) {

        return userService.me(authentication);
    }

    @GetMapping("/search")
    public List<UserSearchResponse> search(
            @RequestParam String query
    ) {

        return userService.search(query);
    }

    @GetMapping("/{userId}")
    public ProfileResponse profile(
            @PathVariable UUID userId,
            Authentication authentication
    ) {

        return userService.profile(userId, authentication);
    }

    @PutMapping("/me")
    public void update(
            @RequestBody @Valid UpdateProfileRequest request,
            Authentication authentication
    ) {
        userService.update(request, authentication);
    }
}
