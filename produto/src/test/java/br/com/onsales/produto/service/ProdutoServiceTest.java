package br.com.onsales.produto.service;

import br.com.onsales.produto.dto.ProdutoCreateOrUpdateDTO;
import br.com.onsales.produto.dto.ProdutoKfkDTO;
import br.com.onsales.produto.dto.ProdutoResponseDTO;
import br.com.onsales.produto.model.Produto;
import br.com.onsales.produto.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository repository;

    @Mock
    private KafkaTemplate<String, ProdutoKfkDTO> kafkaTemplate;

    @InjectMocks
    private ProdutoService service;

    @Test
    void deveCriarProdutoEEnviarEventoKafka() {

        ProdutoCreateOrUpdateDTO dto =
                new ProdutoCreateOrUpdateDTO("Produto", "Desc", BigDecimal.TEN);

        Produto produtoSalvo = new Produto(
                "Produto", "Desc", BigDecimal.TEN, true,
                LocalDateTime.now(), LocalDateTime.now()
        );

        when(repository.save(any())).thenReturn(produtoSalvo);

        ProdutoResponseDTO response = service.criar(dto);

        assertNotNull(response);
        verify(repository).save(any(Produto.class));
        verify(kafkaTemplate)
                .send(eq("estoque-topic"), anyString(), any(ProdutoKfkDTO.class));
    }

    @Test
    void deveListarProdutos() {

        when(repository.findAll())
                .thenReturn(List.of(new Produto()));

        List<ProdutoResponseDTO> resultado = service.listar();

        assertNotNull(resultado);
        verify(repository).findAll();
    }

    @Test
    void deveBuscarProdutoPorId() {

        UUID id = UUID.randomUUID();
        Produto produto = new Produto();
        produto.setId(id);

        when(repository.findById(id))
                .thenReturn(Optional.of(produto));

        ProdutoResponseDTO dto = service.getProdutoId(id);

        assertNotNull(dto);
        assertEquals(id, dto.id());
        verify(repository).findById(id);
    }

    @Test
    void deveAtualizarProduto() {
        UUID id = UUID.randomUUID();

        Produto produto = new Produto();
        produto.setId(id);
        produto.setNome("Antigo");
        produto.setDescricao("Desc");
        produto.setPreco(BigDecimal.ONE);
        produto.setAtivo(true);

        ProdutoCreateOrUpdateDTO dto =
                new ProdutoCreateOrUpdateDTO("Novo", "Novo Desc", BigDecimal.TEN);

        when(repository.findById(id)).thenReturn(Optional.of(produto));

        ProdutoResponseDTO response = service.atualizar(id, dto);

        assertNotNull(response);
        assertEquals("Novo", response.nome());
        assertEquals(BigDecimal.TEN, response.preco());

        verify(repository).findById(id);
        verify(repository, never()).save(any());
    }
}

