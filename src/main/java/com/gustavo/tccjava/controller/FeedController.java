package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.response.PostResponse;
import com.gustavo.tccjava.service.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feed")
@RequiredArgsConstructor
public class FeedController {

    private final FeedService service;

    @GetMapping
    public Page<PostResponse> feed(
            Authentication authentication,
            Pageable pageable
    ) {

        return service.feed(authentication, pageable);
    }
}