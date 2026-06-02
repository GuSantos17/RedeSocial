package com.gustavo.tccjava.dto.response;

import java.util.UUID;

public record UserSearchResponse(

        UUID id,
        String fullName,
        String email,
        String nickname,
        String profileImage

) {
}
