package com.gustavo.tccjava.dto.response;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record ProfileResponse(

        UUID id,
        String fullName,
        String email,
        String nickname,
        LocalDate birthDate,
        String profileImage,
        Boolean isFriend,
        List<PostResponse> posts

) {
}
