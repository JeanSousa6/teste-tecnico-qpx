package com.QpxTest.SongListApi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.QpxTest.SongListApi.dto.ListaDTORequest;
import com.QpxTest.SongListApi.dto.ListaDTOResponse;
import com.QpxTest.SongListApi.model.ListaDeReprodução;
import com.QpxTest.SongListApi.model.Musicas;
import com.QpxTest.SongListApi.repository.ListaRepository;

import jakarta.transaction.Transactional;


@Service
public class ListaService {


    @Autowired
    private final ListaRepository repository;

   public ListaService (ListaRepository repository){
        this.repository = repository;
    }

    
    @Transactional
    public ListaDTOResponse criar(ListaDTORequest request) {
        if(repository.existsByNome(request.nome())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Lista já existente");
        }

        ListaDeReprodução listaDeReprodução =
                new ListaDeReprodução(request.nome(), request.descricao());

        request.musicas().forEach(musica -> listaDeReprodução.addMusica(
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

    @Transactional
    public ListaDTOResponse buscarPorNome(String nome) {
       ListaDeReprodução lista = repository.findByNome(nome)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lista não encontrada."));
        return ListaDTOResponse.listaDTOResponse(lista);
    }

    @Transactional
    public void deletarPorNome(String nome) {     
        ListaDeReprodução lista = repository.findByNome(nome)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lista não encontrada."));
        repository.delete(lista);
    }
}