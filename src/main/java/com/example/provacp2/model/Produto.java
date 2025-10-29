package com.example.provacp2.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @Column(name = "sku", nullable = false, updatable = false)
    public String sku;

    @Column(name = "nome", nullable = false)
    public String nome;

    @Column(name = "categoria", nullable = false)
    public String categoria;

    @Column(name = "preco_unitario", nullable = false)
    public BigDecimal precoUnitario;

    @Column(name = "quantidade_minima_estoque", nullable = false)
    public int quantidadeMinimaEstoque;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    public LocalDate dataCriacao;

    @Column(name = "data_validade", nullable = false, updatable = false)
    public LocalDate dataValidade;

    @Column(name = "estoque_atual", nullable = false)
    public int estoqueAtual;


    public Produto(String sku,
                   String nome,
                   String categoria,
                   BigDecimal precoUnitario,
                   int quantidadeMinimaEstoque,
                   LocalDate dataCriacao,
                   int estoqueInicial) {
        Objects.requireNonNull(sku, "SKU não pode ser nulo");
        Objects.requireNonNull(nome, "Nome não pode ser nulo");
        Objects.requireNonNull(categoria, "Categoria não pode ser nula");
        Objects.requireNonNull(precoUnitario, "Preço unitário não pode ser nulo");
        if (precoUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço unitário não pode ser negativo");
        }
        if (quantidadeMinimaEstoque < 0) {
            throw new IllegalArgumentException("Quantidade mínima em estoque não pode ser negativa");
        }
        if (estoqueInicial < 0) {
            throw new IllegalArgumentException("Estoque inicial não pode ser negativo");
        }

        this.sku = sku;
        this.nome = nome;
        this.categoria = categoria;
        this.precoUnitario = precoUnitario;
        this.quantidadeMinimaEstoque = quantidadeMinimaEstoque;
        this.dataCriacao = dataCriacao != null ? dataCriacao : LocalDate.now();
        this.estoqueAtual = estoqueInicial;
    }


    public void entradaEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade de entrada deve ser positiva");
        }
        this.estoqueAtual += quantidade;
    }

    public void saidaEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade de saída deve ser positiva");
        }
        if (quantidade > this.estoqueAtual) {
            throw new IllegalStateException("Estoque insuficiente para saída");
        }
        this.estoqueAtual -= quantidade;
    }

    public boolean estaAbaixoQuantidadeMinima() {
        return this.estoqueAtual < this.quantidadeMinimaEstoque;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produto)) return false;
        Produto produto = (Produto) o;
        return sku.equals(produto.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }
}
