package com.QpxTest.SongListApi.repository;

import com.QpxTest.SongListApi.model.ListaDeReprodução;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListaRepository extends JpaRepository<ListaDeReprodução, Long> {
}
