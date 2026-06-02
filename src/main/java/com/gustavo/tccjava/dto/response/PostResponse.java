package com.gustavo.tccjava.dto.response;


import com.gustavo.tccjava.enums.PostVisibility;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record PostResponse(

        UUID id,
        String content,
        PostVisibility visibility,
        LocalDateTime createdAt,
        String author,
        Long likesCount,
        List<CommentResponse> comments,
        Long commentsCount

) {
}
