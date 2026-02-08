package br.com.onsales.produto.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record ProdutoKfkDTO(
        @NotBlank(message = "Produto não enviado pelo kfk")
        UUID produtoId
){
}
