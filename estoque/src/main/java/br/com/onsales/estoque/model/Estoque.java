package br.com.onsales.estoque.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "estoque")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@EqualsAndHashCode(of = "id")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(columnDefinition = "BINARY(16)")
    private UUID produtoId;

    private Integer quantidade;

    @Column(name = "quantidade_minima")
    private Integer quantidadeMinima;

    @Column(name = "ativo", nullable = false)
    private boolean ativo;

    @Column(name = "criacao", nullable = false, updatable = false)
    private LocalDateTime criacao;

    @Column(name = "atualizado", updatable = false)
    private LocalDateTime atualizado;

    public Estoque( UUID produtoId, Integer quantidade, Integer quantidadeMinima, LocalDateTime criacao,  LocalDateTime atualizado) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.quantidadeMinima = quantidadeMinima;
        this.criacao = criacao;
        this.atualizado = atualizado;
    }

    public void AtualizacaoEstoque(  UUID produtoId, Integer quantidade, Integer quantidadeMinima, LocalDateTime atualizado) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.quantidadeMinima = quantidadeMinima;
        this.atualizado = atualizado;
    }

    public void RetiradaEstoque(Integer quantidadeEstoque, Integer quantidadeSolicitado){
        this.quantidade = quantidadeEstoque - quantidadeSolicitado;
    }

    public void DevolvendoEstoque(Integer quantidadeEstoque, Integer quantidadeDevolvida){
        this.quantidade = quantidadeEstoque + quantidadeDevolvida;
    }

}

