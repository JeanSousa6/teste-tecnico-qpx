package com.QpxTest.SongListApi.dto;


import com.QpxTest.SongListApi.model.Musicas;

public record MusicaDTOResponse(
        String titulo,
        String artista,
        String album,
        Integer ano,
        String genero
) {

    public static  MusicaDTOResponse MusicaDTOResponse (Musicas m){
        return new MusicaDTOResponse(m.getTitulo(), m.getArtista(), m.getAlbum(), m.getAno(), m.getGenero());
    }
}
