package com.gustavo.tccjava.dto.request;

import com.gustavo.tccjava.enums.PostVisibility;
import jakarta.validation.constraints.NotNull;

public record UpdatePostVisibilityRequest(

        @NotNull(message = "Visibilidade é obrigatória")
        PostVisibility visibility
) {
}