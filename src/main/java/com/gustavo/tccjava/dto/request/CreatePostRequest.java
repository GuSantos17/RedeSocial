package com.gustavo.tccjava.dto.request;

import com.gustavo.tccjava.enums.PostVisibility;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePostRequest(

        @NotBlank(message = "Conteúdo é obrigatório")
        @Size(max = 2000, message = "Máximo de 2000 caracteres")
        String content,

        @NotNull(message = "Visibilidade é obrigatória")
        PostVisibility visibility

) {
}
