package br.com.onsales.estoque.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record EstoqueCreateOrUpdateDTO(
        @NotNull(message = "Produto não localizado!")
        UUID produtoId,

        @NotNull
        @Positive
        Integer quantidade,

        @NotNull
        @Positive
        Integer quantidadeMinima

)
{
}
