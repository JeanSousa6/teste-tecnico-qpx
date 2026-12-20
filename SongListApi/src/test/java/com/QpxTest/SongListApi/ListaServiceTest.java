package com.QpxTest.SongListApi;
import com.QpxTest.SongListApi.dto.ListaDTORequest;
import com.QpxTest.SongListApi.dto.ListaDTOResponse;
import com.QpxTest.SongListApi.dto.MusicaDTORequest;
import com.QpxTest.SongListApi.model.ListaDeReprodução;
import com.QpxTest.SongListApi.repository.ListaRepository;
import com.QpxTest.SongListApi.service.ListaService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListaServiceTest {

    @Mock
    private ListaRepository repository;

    @InjectMocks
    private ListaService listaService;

    @Test
    @DisplayName("Deve criar a lista com as músicas")
    void criarListaDeMusicas() {

        // ARRANGE - Criação do Cenário - por exemplo: inserir músicas na lista
        MusicaDTORequest musica1 = new MusicaDTORequest(
                "Boys Don't Cry", "The Cure", "Boys Don't Cry", 1980, "Post-punk");
        MusicaDTORequest musica2 = new MusicaDTORequest(
                "A Forest", "The Cure", "Seventeen Seconds", 1980, "Post-punk");

        //criação da lista
        ListaDTORequest request = new ListaDTORequest(
                "The Cure",
                "Músicas do The Cure e seus álbuns",
                List.of(musica1, musica2));

        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        // ACT -Execução
        ListaDTOResponse resultado = listaService.criar(request);

        // ASSERT -Validação do teste
        assertEquals("The Cure", resultado.nome());
        assertEquals("Músicas do The Cure e seus álbuns", resultado.descricao());
        assertEquals(2, resultado.musicas().size());
    }


    @Test
    @DisplayName("Testando a consulta")
    void buscaPorNomeETodos(){

        ListaDeReprodução l1 = new ListaDeReprodução("The Cure" , "Músicas do The Cure");
        ListaDeReprodução l2 = new ListaDeReprodução("Black Sabbath", "Fase clássica com Ozzy Osbourne");
        when(repository.findAll()).thenReturn(List.of(l1, l2));

        List<ListaDTOResponse> resultado = listaService.listarTodos();

        //Validando a quantidade de listas inseridas na API
        assertEquals(2, resultado.size());
        //Validando busca por nome
        assertEquals("The Cure" , resultado.get(0).nome());
        assertEquals("Black Sabbath" , resultado.get(1).nome());
        //E validado busca por descrição
        assertEquals("Fase clássica com Ozzy Osbourne" , resultado.get(1).descricao());

    }





}
