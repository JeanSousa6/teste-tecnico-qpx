package com.QpxTest.SongListApi.model;


import jakarta.persistence.*;

@Entity
@Table(name = "tb_musicas")
public class Musicas {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //ter pelo menos um titulo com o restante opcional

    @Column(nullable = false , unique = true)
    private String titulo;
    @Column(nullable = false , unique = true)
    private String artista;
    private String album;
    private Integer ano;
    private String genero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lista_id", nullable = false)
    private ListaDeReprodução listaDeReprodução;


    protected Musicas() {
    }

    public Musicas(String titulo, String artista, String album, Integer ano, String genero, ListaDeReprodução listaDeReprodução) {
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.ano = ano;
        this.genero = genero;
        this.listaDeReprodução = listaDeReprodução;
    }

    public Musicas(String titulo, String artista) {
       this(titulo, artista, null, null, null, null );
    }



    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public ListaDeReprodução getListaDeProdução() {
        return listaDeReprodução;

    }

    public void setListaDeReprodução(ListaDeReprodução listaDeReprodução) {
        this.listaDeReprodução = listaDeReprodução;
    }
}
