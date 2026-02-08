package br.com.onsales.produto.controller;


import br.com.onsales.produto.dto.ProdutoCreateOrUpdateDTO;
import br.com.onsales.produto.dto.ProdutoResponseDTO;
import br.com.onsales.produto.repository.ProdutoRepository;
import br.com.onsales.produto.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> buscar (){
        List<ProdutoResponseDTO> produtos = produtoService.listar();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhe(@PathVariable UUID id){
        var produto = produtoRepository.getReferenceById(id);
        return ResponseEntity.ok( new ProdutoResponseDTO(produto));
    }

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> criar(@RequestBody @Valid ProdutoCreateOrUpdateDTO dto){

        ProdutoResponseDTO produto = produtoService.criar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produto);

    }

    @PutMapping("/{id}")
    public ResponseEntity atualizar(@PathVariable UUID id, @RequestBody @Valid ProdutoCreateOrUpdateDTO dto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produtoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable UUID id) {
        produtoService.excluir(id);
    }
}
