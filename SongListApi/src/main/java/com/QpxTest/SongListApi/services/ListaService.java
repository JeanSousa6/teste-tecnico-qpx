package com.QpxTest.SongListApi.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.QpxTest.SongListApi.dto.ListaDTORequest;
import com.QpxTest.SongListApi.dto.ListaDTOResponse;
import com.QpxTest.SongListApi.model.ListaDeReprodução;
import com.QpxTest.SongListApi.model.Musicas;
import com.QpxTest.SongListApi.repository.ListaRepository;

import jakarta.transaction.Transactional;


@Service
public class ListaService {


    private final ListaRepository repository;

    public ListaService (ListaRepository repository){
        this.repository = repository;
    }

    
    @Transactional
    public ListaDTOResponse criar(ListaDTORequest request) {
        ListaDeReprodução listaDeReprodução =
                new ListaDeReprodução(request.nome(), request.descricao());

        request.lista().forEach(musica -> listaDeReprodução.addMusica(
                new Musicas(
                        musica.titulo(),
                        musica.artista(),
                        musica.album(),
                        musica.ano(),
                        musica.genero(),
                        listaDeReprodução)));

        ListaDeReprodução listaSalva = repository.save(listaDeReprodução);
        return ListaDTOResponse.listaDTOResponse(listaSalva);
    }



    @Transactional
    public List<ListaDTOResponse> listarTodos() {
        return repository.findAll().stream().map(ListaDTOResponse::listaDTOResponse).toList();
    }



}
