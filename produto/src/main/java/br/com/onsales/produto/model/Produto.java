package br.com.onsales.produto.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "produto")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@EqualsAndHashCode(of = "id")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;

    @Column(precision = 15, scale = 2, nullable = false)
    private BigDecimal preco;

    private Boolean ativo;

    @Column(name = "criacao", nullable = false, updatable = true)
    private LocalDateTime criacao;

    @Column(name = "atualizado", nullable = false, updatable = false)
    private LocalDateTime atualizado;

    public Produto(String nome, String descricao, BigDecimal preco, Boolean ativo, LocalDateTime criacao, LocalDateTime atualizado) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.ativo = ativo;
        this.criacao = criacao;
        this.atualizado = atualizado;
    }

    public void AtualizacaoProduto(String nome, String descricao, BigDecimal preco, LocalDateTime atualizado ) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.atualizado = atualizado;
    }
    public void DesativarProduto(Boolean ativo){
        this.ativo = ativo;
    }
}
