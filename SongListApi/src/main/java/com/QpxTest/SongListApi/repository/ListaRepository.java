package com.QpxTest.SongListApi.repository;

import com.QpxTest.SongListApi.model.ListaDeReprodução;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ListaRepository extends JpaRepository<ListaDeReprodução, Long> {

        Optional<ListaDeReprodução> findByNome(String nome);
        boolean existsByNome(String nome);

}
