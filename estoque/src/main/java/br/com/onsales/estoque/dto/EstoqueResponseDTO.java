package br.com.onsales.estoque.dto;

import br.com.onsales.estoque.model.Estoque;

import java.time.LocalDateTime;
import java.util.UUID;

public record EstoqueResponseDTO(
        UUID id,
        UUID produtoId,
        Integer quantidade,
        Integer quantidadeMinima,
        LocalDateTime criacao,
        LocalDateTime atualizado
) {
    public EstoqueResponseDTO(Estoque estoque){
        this(
                estoque.getId(),
                estoque.getProdutoId(),
                estoque.getQuantidade(),
                estoque.getQuantidadeMinima(),
                estoque.getCriacao(),
                estoque.getAtualizado()
        );
    }
}

