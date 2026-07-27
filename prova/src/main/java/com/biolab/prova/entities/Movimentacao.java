package com.biolab.prova.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacao")
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo", nullable = false)
    private String tipo;

    @Column(name = "quantidade",nullable = false)
    private Integer quantidade;

    @Column(name = "valor_total",nullable = false)
    private BigDecimal valorTotal;

    @Column(name = "data_movimentacao",nullable = false)
    private LocalDateTime dataMovimentacao;

    @Column(name = "produto_id",nullable = false)
    private Long produtoId;

    public Movimentacao() {}

    public Movimentacao(String tipo, Integer quantidade, BigDecimal valorTotal, LocalDateTime dataMovimentacao, Long produtoId) {
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
        this.dataMovimentacao = dataMovimentacao;
        this.produtoId = produtoId;
    }

    public Movimentacao(Long id, String tipo, Integer quantidade, BigDecimal valorTotal, LocalDateTime dataMovimentacao, Long produtoId) {
        this.id = id;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
        this.dataMovimentacao = dataMovimentacao;
        this.produtoId = produtoId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(LocalDateTime dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }
}