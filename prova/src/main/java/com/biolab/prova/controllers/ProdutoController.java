package com.biolab.prova.controllers;

import com.biolab.prova.entities.Produto;
import com.biolab.prova.repositories.ProdutoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Produto produto) {


        if (produto.getCategoriaId() == null) {
            return ResponseEntity.badRequest().body("A categoria do produto é obrigatória!");
        }

        if (produto.getQuantidade() == null || produto.getQuantidade() < 0) {
            return ResponseEntity.badRequest().body("A quantidade deve ser informada e não pode ser negativa!");
        }

        if (produto.getValorUnitario() == null || produto.getValorUnitario().compareTo(BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body("O valor unitário deve ser maior que zero!");
        }

        Produto produtoSalvo = produtoRepository.save(produto);
        return ResponseEntity.ok(produtoSalvo);
    }
}