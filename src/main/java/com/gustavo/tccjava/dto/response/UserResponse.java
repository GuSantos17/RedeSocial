package com.gustavo.tccjava.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record UserResponse(

        UUID id,
        String fullName,
        String email,
        String nickname,
        LocalDate birthDate,
        String profileImage

) {
}
