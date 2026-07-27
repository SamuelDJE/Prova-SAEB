package com.biolab.prova.controllers;

import com.biolab.prova.entities.Movimentacao;
import com.biolab.prova.repositories.MovimentacaoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoRepository movimentacaoRepository;

    public MovimentacaoController(MovimentacaoRepository movimentacaoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @GetMapping
    public List<Movimentacao> listarTodas() {
        return movimentacaoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Movimentacao movimentacao) {

        if (movimentacao.getProdutoId() == null) {
            return ResponseEntity.badRequest().body("O produto_id é obrigatório!");
        }

        if (movimentacao.getTipo() == null || movimentacao.getTipo().isBlank()) {
            return ResponseEntity.badRequest().body("O tipo da movimentação é obrigatório!");
        }

        if (movimentacao.getQuantidade() == null || movimentacao.getQuantidade() <= 0) {
            return ResponseEntity.badRequest().body("A quantidade deve ser maior que zero!");
        }

        if (movimentacao.getValorTotal() == null || movimentacao.getValorTotal().compareTo(BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body("O valor total deve ser maior que zero!");
        }

        if (movimentacao.getDataMovimentacao() == null) {
            return ResponseEntity.badRequest().body("A data da movimentação é obrigatória!");
        }

        Movimentacao movimentacaoSalva = movimentacaoRepository.save(movimentacao);
        return ResponseEntity.ok(movimentacaoSalva);
    }

}