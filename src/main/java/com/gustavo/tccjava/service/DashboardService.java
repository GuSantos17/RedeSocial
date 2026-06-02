package com.gustavo.tccjava.service;

import com.gustavo.tccjava.dto.response.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final UserService userService;
    private final FriendshipService friendshipService;
    private final FeedService feedService;

    public DashboardResponse dashboard(
            Authentication authentication,
            Pageable pageable
    ) {

        UserResponse user =
                userService.me(authentication);

        var pending =
                friendshipService.pending(authentication);

        Page<PostResponse> feed =
                feedService.feed(authentication, pageable);

        return new DashboardResponse(
                user,
                pending,
                feed
        );
    }
}
