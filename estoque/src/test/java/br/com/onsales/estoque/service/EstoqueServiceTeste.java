package br.com.onsales.estoque.service;

import br.com.onsales.estoque.dto.EstoqueCreateOrUpdateDTO;
import br.com.onsales.estoque.dto.EstoqueResponseDTO;
import br.com.onsales.estoque.dto.ProdutoCriadoEvent;
import br.com.onsales.estoque.model.Estoque;
import br.com.onsales.estoque.repository.EstoqueRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EstoqueServiceTeste {

    @Mock
    private EstoqueRepository repository;

    @Mock
    private KafkaTemplate<String, ProdutoCriadoEvent> kafkaTemplate;

    @InjectMocks
    private EstoqueService service;

    @Test
    void deveCriarEstoque(){
        EstoqueCreateOrUpdateDTO dto = new EstoqueCreateOrUpdateDTO(
                UUID.randomUUID(),
                10,
                10
        );

        Estoque estoque = new Estoque(
                dto.produtoId(),
                dto.quantidade(),
                dto.quantidadeMinima(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(repository.save(any())).thenReturn(estoque);

        EstoqueResponseDTO res = service.criar(dto);

        assertNotNull(res);
        verify(repository).save(any(Estoque.class));
    }


    @Test
    void deveListarOEstoque() {

        when(repository.findAll())
                .thenReturn(List.of(new Estoque()));

        List<EstoqueResponseDTO> resultado = service.listar();

        assertNotNull(resultado);
        verify(repository).findAll();
    }

    @Test
    void deveBuscarProdutoPorId() {

        UUID id = UUID.randomUUID();
        Estoque estoque = new Estoque();
        estoque.setId(id);

        when(repository.findById(id))
                .thenReturn(Optional.of(estoque));

        EstoqueResponseDTO dto = service.getEstoqueById(id);

        assertNotNull(dto);
        assertEquals(id, dto.id());
        verify(repository).findById(id);
    }

    @Test
    void deveAtualizarEstoque() {
        UUID id = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();

        Estoque produto = new Estoque();
        produto.setId(id);
        produto.setProdutoId(id2);
        produto.setQuantidade(10);
        produto.setQuantidadeMinima(10);
        produto.setAtivo(true);

        EstoqueCreateOrUpdateDTO dto = new EstoqueCreateOrUpdateDTO(
                id2,
                10,
                10
        );

        when(repository.findById(id)).thenReturn(Optional.of(produto));

        EstoqueResponseDTO response = service.atualizar(id, dto);

        assertNotNull(response);
        assertEquals(id2, response.produtoId());
        assertEquals(10, response.quantidade());
        assertEquals(10, response.quantidadeMinima());

        verify(repository).findById(id);
        verify(repository, never()).save(any());
    }


}
