package com.gustavo.tccjava.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(

        Integer status,
        String message,
        LocalDateTime timestamp,
        Map<String, String> errors

) {
}
