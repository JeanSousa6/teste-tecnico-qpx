package com.QpxTest.SongListApi.dto;


import com.QpxTest.SongListApi.model.Musicas;

public record MusicaDTOResponse(
        String titulo,
        String artista,
        String album,
        Integer ano,
        String genero
) {

}
