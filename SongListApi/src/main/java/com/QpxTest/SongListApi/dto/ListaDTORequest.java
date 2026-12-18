package com.QpxTest.SongListApi.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record ListaDTORequest(
        @NotBlank
        String nome , String descricao, List<MusicaDTORequest> lista) {
}
