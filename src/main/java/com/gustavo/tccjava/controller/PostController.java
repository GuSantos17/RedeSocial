package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.request.CreatePostRequest;
import com.gustavo.tccjava.dto.request.UpdatePostVisibilityRequest;
import com.gustavo.tccjava.dto.response.PostResponse;
import com.gustavo.tccjava.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService service;

    @PostMapping
    public ResponseEntity<Void> create(
            @RequestBody @Valid CreatePostRequest request,
            Authentication authentication
    ) {

        service.create(request, authentication);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @GetMapping("/me")
    public Page<PostResponse> myPosts(
            Authentication authentication,
            Pageable pageable
    ) {

        return service.myPosts(authentication, pageable);
    }

    @PatchMapping("/{postId}/visibility")
    public void updateVisibility(
            @PathVariable UUID postId,
            @RequestBody @Valid UpdatePostVisibilityRequest request,
            Authentication authentication
    ) {

        service.updateVisibility(
                postId,
                request,
                authentication
        );
    }
}