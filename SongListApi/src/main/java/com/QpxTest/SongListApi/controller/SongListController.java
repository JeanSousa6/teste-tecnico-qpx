package com.QpxTest.SongListApi.controller;

import org.springframework.web.bind.annotation.RestController;

import com.QpxTest.SongListApi.dto.ListaDTORequest;
import com.QpxTest.SongListApi.dto.ListaDTOResponse;
import com.QpxTest.SongListApi.services.ListaService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;

import java.util.List;

import org.springframework.http.HttpStatus;     



@RestController
@RequestMapping("/lists")
public class SongListController {


    private final ListaService service;

    public SongListController(ListaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ListaDTOResponse> criarLista(@RequestBody ListaDTORequest request) {
        ListaDTOResponse listaCriada = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(listaCriada);
    }

    @GetMapping
    public ResponseEntity<List<ListaDTOResponse>> listarListas() {
        List<ListaDTOResponse> listas = service.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(listas);
    }


}