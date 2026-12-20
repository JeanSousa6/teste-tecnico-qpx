package com.QpxTest.SongListApi.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record ListaDTORequest(
        @NotBlank
        String nome , String descricao, @JsonAlias("músicas") List<MusicaDTORequest> musicas) {
}
