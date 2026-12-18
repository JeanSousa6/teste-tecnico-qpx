package com.QpxTest.SongListApi.dto;

import jakarta.validation.constraints.NotBlank;

public record MusicaDTORequest(
        @NotBlank(message = "Titulo obrigatório")
        String titulo,
        @NotBlank(message = "Nome do artista obrigatório")
        String artista,
        String album,
        Integer ano,
        String genero) {
}
