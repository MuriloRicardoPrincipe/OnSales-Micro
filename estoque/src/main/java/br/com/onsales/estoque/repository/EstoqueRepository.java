package br.com.onsales.estoque.repository;

import br.com.onsales.estoque.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EstoqueRepository extends JpaRepository<Estoque, UUID> {
    boolean existsByProdutoId(UUID produtoId);
}
