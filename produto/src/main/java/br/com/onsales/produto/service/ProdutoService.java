package br.com.onsales.produto.service;


import br.com.onsales.produto.dto.ProdutoCreateOrUpdateDTO;
import br.com.onsales.produto.dto.ProdutoKfkDTO;
import br.com.onsales.produto.dto.ProdutoResponseDTO;
import br.com.onsales.produto.model.Produto;
import br.com.onsales.produto.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;
    @Autowired
    private final KafkaTemplate<String, ProdutoKfkDTO> kafkaTemplate;

    public ProdutoService(ProdutoRepository produtoRepository, KafkaTemplate<String, ProdutoKfkDTO> kafkaTemplate) {
        this.repository = produtoRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public List<ProdutoResponseDTO> listar(){
        return repository.findAll().stream().map(ProdutoResponseDTO::new).toList();
    }

    public ProdutoResponseDTO getProdutoId(UUID id) {

        Produto produto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        return mapToResponse(produto);
    }

    public ProdutoResponseDTO criar(ProdutoCreateOrUpdateDTO dto){

        Produto produto = new Produto(
                dto.nome(),
                dto.descricao(),
                dto.preco(),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()

        );

        repository.save(produto);


        ProdutoKfkDTO event = new ProdutoKfkDTO(
                produto.getId()
        );

        kafkaTemplate.send(
                "estoque-topic",
                String.valueOf(produto.getId()),
                event
        );

        return mapToResponse(produto);
    }

    @Transactional
    public ProdutoResponseDTO atualizar(UUID id, ProdutoCreateOrUpdateDTO dto){

        var produto = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não localizado!"));

        produto.AtualizacaoProduto(
                dto.nome(),
                dto.descricao(),
                dto.preco(),
                LocalDateTime.now()
        );

        return mapToResponse(produto);
    }

    @Transactional
    public void desativar(UUID id){
        var produto = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        produto.DesativarProduto(false);
    }

    public void excluir(UUID id){
        var produto = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        repository.delete(produto);
    }

    private ProdutoResponseDTO mapToResponse(Produto produto) {
        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getAtivo(),
                produto.getCriacao(),
                produto.getAtualizado()
        );
    }
}