package br.com.onsales.estoque.controller;


import br.com.onsales.estoque.dto.EstoqueCreateOrUpdateDTO;
import br.com.onsales.estoque.dto.EstoqueResponseDTO;
import br.com.onsales.estoque.repository.EstoqueRepository;
import br.com.onsales.estoque.service.EstoqueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/estoque")
public class EstoqueController {

    @Autowired
    EstoqueRepository estoqueRepository;

    @Autowired
    EstoqueService estoqueService;

    @GetMapping
    public ResponseEntity<List<EstoqueResponseDTO>> buscar (){
        List<EstoqueResponseDTO> estoque = estoqueService.listar();
        return ResponseEntity.ok(estoque);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhe(@PathVariable UUID id){
        var estoque = estoqueRepository.getReferenceById(id);
        return ResponseEntity.ok( new EstoqueResponseDTO(estoque));
    }

    @PutMapping("/{id}")
    public ResponseEntity atualizar(@PathVariable UUID id, @RequestBody @Valid EstoqueCreateOrUpdateDTO dto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estoqueService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable UUID id) {
        estoqueService.excluir(id);
    }
}

