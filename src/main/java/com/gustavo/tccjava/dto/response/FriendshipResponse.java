package com.gustavo.tccjava.dto.response;

import java.util.UUID;

public record FriendshipResponse(

        UUID id,
        String name,
        String email

) {
}
