package br.com.onsales.estoque.controller;

import br.com.onsales.estoque.dto.EstoqueResponseDTO;
import br.com.onsales.estoque.service.EstoqueService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EstoqueController.class)
@AutoConfigureMockMvc(addFilters = false)
public class EstoqueControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EstoqueService service;

    @Test
    void deveCriarEstoque() throws Exception {

        UUID id = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        LocalDateTime data =LocalDateTime.now();

        when(service.criar(any()))
                .thenReturn(new EstoqueResponseDTO(
                        id,
                        id2,
                        10,
                        10,
                        data,
                        data
                ));

        mockMvc.perform(
                        post("/estoque")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "produtoId": "%s",
                                      "quantidade": 10,
                                      "quantidadeMinima": 10
                                    }
                                """.formatted(id2))
                )
                .andExpect(status().isCreated());
    }

    @Test
    void deveAtualizarProduto() throws Exception {

        UUID id = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        LocalDateTime data =LocalDateTime.now();

        when(service.atualizar(eq(id), any()))
                .thenReturn(new EstoqueResponseDTO(
                        id,
                        id2,
                        10,
                        10,
                        data,
                        data
                ));

        mockMvc.perform(
                        put("/estoque/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "produtoId": "%s",
                                      "quantidade": 10,
                                      "quantidadeMinima": 10
                                    }
                                """.formatted(id2))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.produtoId").value(id2.toString()))
                .andExpect(jsonPath("$.quantidade").value(10))
                .andExpect(jsonPath("$.quantidadeMinima").value(10));
    }


    @Test
    void deveListarProdutos() throws Exception {

        UUID id = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        LocalDateTime data =LocalDateTime.now();

        when(service.listar()).thenReturn(List.of(
                new EstoqueResponseDTO(
                        id,
                        id2,
                        10,
                        10,
                        data,
                        data
                )
        ));

        mockMvc.perform(get("/estoque"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(id.toString()))
                .andExpect(jsonPath("$[0].produtoId").value(id2.toString()))
                .andExpect(jsonPath("$[0].quantidade").value(10))
                .andExpect(jsonPath("$[0].quantidadeMinima").value(10));
    }

    @Test
    void deveBuscarProdutoPorId() throws Exception {


        UUID id = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        LocalDateTime data =LocalDateTime.now();

        when(service.getEstoqueById(id)).thenReturn(
                new EstoqueResponseDTO(
                        id,
                        id2,
                        10,
                        10,
                        data,
                        data
                )
        );

        mockMvc.perform(get("/estoque/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.produtoId").value(id2.toString()))
                .andExpect(jsonPath("$.quantidade").value(10))
                .andExpect(jsonPath("$.quantidadeMinima").value(10));
    }


}
