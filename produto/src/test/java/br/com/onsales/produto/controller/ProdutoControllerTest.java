package br.com.onsales.produto.controller;

import br.com.onsales.produto.dto.ProdutoResponseDTO;
import br.com.onsales.produto.service.ProdutoService;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProdutoController.class)
@AutoConfigureMockMvc(addFilters = false)
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProdutoService service;

    @Test
    void deveCriarProduto() throws Exception {

        when(service.criar(any()))
                .thenReturn(new ProdutoResponseDTO(
                        UUID.randomUUID(),
                        "Produtos",
                        "Teste",
                        BigDecimal.TEN,
                        true,
                        LocalDateTime.now(),
                        LocalDateTime.now()
                ));

        mockMvc.perform(
                        post("/produtos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "nome": "Produto",
                                      "descricao": "Teste",
                                      "preco": 10
                                    }
                                """)
                )
                .andExpect(status().isCreated());
    }

    @Test
    void deveAtualizarProduto() throws Exception {

        UUID id = UUID.randomUUID();

        when(service.atualizar(eq(id), any()))
                .thenReturn(new ProdutoResponseDTO(
                        id,
                        "Produto Atualizado",
                        "Nova Desc",
                        BigDecimal.valueOf(20),
                        true,
                        LocalDateTime.now(),
                        LocalDateTime.now()
                ));

        mockMvc.perform(
                        put("/produtos/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                        {
                          "nome": "Produto Atualizado",
                          "descricao": "Nova Desc",
                          "preco": 20
                        }
                    """)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Produto Atualizado"));
    }


    @Test
    void deveListarProdutos() throws Exception {

        when(service.listar()).thenReturn(List.of(
                new ProdutoResponseDTO(
                        UUID.randomUUID(),
                        "Produto 1",
                        "Desc",
                        BigDecimal.TEN,
                        true,
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        ));

        mockMvc.perform(get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Produto 1"));
    }

    @Test
    void deveBuscarProdutoPorId() throws Exception {

        UUID id = UUID.randomUUID();

        when(service.getProdutoId(id)).thenReturn(
                new ProdutoResponseDTO(
                        id,
                        "Produto",
                        "Desc",
                        BigDecimal.TEN,
                        true,
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );

        mockMvc.perform(get("/produtos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nome").value("Produto"));
    }


}