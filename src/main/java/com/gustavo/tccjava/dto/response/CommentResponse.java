package com.gustavo.tccjava.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record CommentResponse(

        UUID id,
        String content,
        String author,
        LocalDateTime createdAt

) {
}