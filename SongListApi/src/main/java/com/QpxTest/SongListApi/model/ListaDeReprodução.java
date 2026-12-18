package com.QpxTest.SongListApi.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_lista")
public class ListaDeReprodução {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String descricao;

    @OneToMany(mappedBy = "listaDeReprodução" , cascade = CascadeType.ALL)
    private List<Musicas> musicas = new ArrayList<>();

    protected ListaDeReprodução() {
    }

    public ListaDeReprodução(String nome, String descricao){
        this.nome = nome;
        this.descricao = descricao;
    }


    public void addMusica(Musicas musica)
    {
        musicas.add(musica);
        musica.setListaDeReprodução(this);
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }


    public List<Musicas> getMusicas() {
        return musicas;
    }




}
