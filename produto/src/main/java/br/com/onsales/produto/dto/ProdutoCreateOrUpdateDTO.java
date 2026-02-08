package br.com.onsales.produto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutoCreateOrUpdateDTO(
        @NotBlank(message = "Informe o nome!")
        String nome,
        @NotBlank(message = "Informe uma descrição!")
        String descricao,

        @NotNull(message = "Informe o preço!")
        @Positive(message = "Valor do produto deve ser maior que 0!")
        BigDecimal preco
) {
}
