package com.gustavo.tccjava.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCommentRequest(

        @NotBlank(message = "Comentário é obrigatório")
        @Size(max = 1000, message = "Máximo de 1000 caracteres")
        String content

) {
}
