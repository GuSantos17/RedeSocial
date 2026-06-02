package com.gustavo.tccjava.controller;

import com.gustavo.tccjava.dto.response.FriendshipResponse;
import com.gustavo.tccjava.service.FriendshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/friendships")
@RequiredArgsConstructor
public class FriendshipController {

    private final FriendshipService service;

    @PostMapping("/request/{userId}")
    public void request(
            @PathVariable UUID userId,
            Authentication authentication
    ) {

        service.request(userId, authentication);
    }

    @PutMapping("/{friendshipId}/accept")
    public void accept(
            @PathVariable UUID friendshipId,
            Authentication authentication
    ) {

        service.accept(friendshipId, authentication);
    }

    @GetMapping("/pending")
    public List<FriendshipResponse> pending(
            Authentication authentication
    ) {

        return service.pending(authentication);
    }

    @DeleteMapping("/{friendId}")
    public void remove(
            @PathVariable UUID friendId,
            Authentication authentication
    ) {

        service.remove(friendId, authentication);
    }

    @GetMapping
    public List<FriendshipResponse> list(
            @RequestParam(required = false)
            String query,

            Authentication authentication
    ) {

        return service.list(
                query,
                authentication
        );
    }
}
