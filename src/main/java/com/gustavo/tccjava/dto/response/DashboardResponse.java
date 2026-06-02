package com.gustavo.tccjava.dto.response;

import org.springframework.data.domain.Page;

import java.util.List;

public record DashboardResponse(

        UserResponse user,
        List<FriendshipResponse> pendingFriendships,
        Page<PostResponse> feed

) {
}
