package com.QpxTest.SongListApi.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record ListaDTORequest(
        @NotBlank
        String titulo , String descricao, List<MusicaDTORequest> lista) {
}
