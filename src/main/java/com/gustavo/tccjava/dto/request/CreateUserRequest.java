package com.gustavo.tccjava.dto.request;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateUserRequest (
    @NotBlank(message = "Nome completo é obrigatório")
    @Size(max = 255, message = "Nome deve ter no máximo 255 caracteres")
    String fullName,

    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail inválido")
    @Size(max = 255, message = "E-mail deve ter no máximo 255 caracteres")
    String email,

    @Size(max = 255)
    String nickname,

    @NotNull
    LocalDate birthDate,

    @NotBlank
    @Size(max = 128)
    String password,

    @Size(max = 512)
    String profileImage
){
}
