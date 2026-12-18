package com.QpxTest.SongListApi.dto;

import com.QpxTest.SongListApi.model.ListaDeReprodução;

import java.util.List;

public record ListaDTOResponse(String nome, String descricao, List<MusicaDTOResponse> musicas) {

    public static ListaDTOResponse listaDTOResponse(ListaDeReprodução l){
        return new ListaDTOResponse(
                l.getNome(),
                l.getDescricao(),
                l.getMusicas().stream().map(m -> new MusicaDTOResponse(
                        m.getTitulo(),
                        m.getArtista(),
                        m.getAlbum(), m.getAno(), m.getGenero()))
                        .toList());
    }


}