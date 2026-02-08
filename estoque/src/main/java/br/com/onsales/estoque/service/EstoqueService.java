package br.com.onsales.estoque.service;


import br.com.onsales.estoque.dto.EstoqueCreateOrUpdateDTO;
import br.com.onsales.estoque.dto.EstoqueResponseDTO;
import br.com.onsales.estoque.dto.ProdutoCriadoEvent;
import br.com.onsales.estoque.exception.EstoqueKfError;
import br.com.onsales.estoque.model.Estoque;
import br.com.onsales.estoque.repository.EstoqueRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EstoqueService {

    @Autowired
    private EstoqueRepository estoqueRepository;

    public EstoqueService(EstoqueRepository estoqueRepository)
    {
        this.estoqueRepository = estoqueRepository;
    }

    public List<EstoqueResponseDTO> listar(){
        return estoqueRepository.findAll().stream().map(EstoqueResponseDTO::new).toList();
    }

    @Transactional
    @KafkaListener(topics = "estoque-topic", groupId = "grupo-estoque")
    @RetryableTopic(
            attempts = "5",
            backoff = @Backoff(delay = 3000),
            autoCreateTopics = "true",
            kafkaTemplate = "dltKafkaTemplate"
    )
    public void consumirProdutoKf(
            @Payload ProdutoCriadoEvent event,
            @Header(KafkaHeaders.RECEIVED_KEY) String key,
            Acknowledgment acknowledgment
    ) {
        try {
            System.out.println("Produto recebido: {}" + event.produtoId());

            if (estoqueRepository.existsByProdutoId(event.produtoId())) {
                acknowledgment.acknowledge();
                return;
            }

            Estoque estoque = new Estoque(
                    event.produtoId(),
                    10,
                    10,
                    LocalDateTime.now(),
                    LocalDateTime.now()
            );

            estoqueRepository.save(estoque);

            acknowledgment.acknowledge();

        } catch (Exception e) {
            throw new EstoqueKfError(
                    "Erro ao processar produto " + event.produtoId(), e
            );
        }
    }


//
//    @KafkaListener(topics = "estoque-topic", groupId = "grupo-estoque")
//    public void consumirProdutoKf(ProdutoCriadoEvent event) {
//        System.out.println("Produto recebido: " + event.produtoId());
//    }
    @Transactional
    public EstoqueResponseDTO atualizar(UUID id, EstoqueCreateOrUpdateDTO dto){

        var estoque = estoqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estoque não encontrado"));

        estoque.AtualizacaoEstoque(
                dto.produtoId(),
                dto.quantidade(),
                dto.quantidadeMinima(),
                LocalDateTime.now()
        );

        return new EstoqueResponseDTO(
                estoque.getId(),
                estoque.getProdutoId(),
                estoque.getQuantidade(),
                estoque.getQuantidadeMinima(),
                estoque.getCriacao(),
                estoque.getAtualizado()
        );
    }

    public void excluir(UUID id) {
        var estoque = estoqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estoque não encontrado"));
        estoqueRepository.delete(estoque);

    }

}

