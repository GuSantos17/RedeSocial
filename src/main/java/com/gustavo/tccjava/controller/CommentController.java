package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.request.CreateCommentRequest;
import com.gustavo.tccjava.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService service;

    @PostMapping("/{postId}/comments")
    public void create(
            @PathVariable UUID postId,
            @RequestBody @Valid CreateCommentRequest request,
            Authentication authentication
    ) {

        service.create(postId, request, authentication);
    }
}