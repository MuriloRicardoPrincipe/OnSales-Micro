package br.com.onsales.estoque.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record ProdutoCriadoEvent(
        @NotBlank(message = "Produto não enviado pelo kfk")
        UUID produtoId
){
}
