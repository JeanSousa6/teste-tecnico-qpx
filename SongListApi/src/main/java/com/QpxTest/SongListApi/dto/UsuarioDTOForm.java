package com.QpxTest.SongListApi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioDTOForm(
        @NotBlank(message = "Informe o login.")
        String login,
        @NotBlank(message = "informe a senha")
        @Size(min = 8 , message = "Ter pelo menos 8 caracteres")
        String senha
) {
}
