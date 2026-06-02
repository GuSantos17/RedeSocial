package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class LikeController {

    private final LikeService service;

    @PostMapping("/{postId}/like")
    public void like(
            @PathVariable UUID postId,
            Authentication authentication
    ) {

        service.like(postId, authentication);
    }

    @DeleteMapping("/{postId}/like")
    public void unlike(
            @PathVariable UUID postId,
            Authentication authentication
    ) {

        service.unlike(postId, authentication);
    }
}
