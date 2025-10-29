package com.example.provacp2.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "movimentacao_estoque")
public class MovimentacaoEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_sku", referencedColumnName = "sku", nullable = false)
    private Produto produto;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private String tipo;

    @Column(name = "quantidade", nullable = false)
    private int quantidade;

    @Column(name = "data_movimentacao", nullable = false, updatable = false)
    private LocalDateTime dataMovimentacao;

    @Column(name = "lote")
    private String lote;

    @Column(name = "data_validade")
    private LocalDateTime dataValidade;



    public MovimentacaoEstoque(Builder builder) {
        this.produto = builder.produto;
        this.tipo = builder.tipo;
        this.quantidade = builder.quantidade;
        this.dataMovimentacao = builder.dataMovimentacao != null ? builder.dataMovimentacao : LocalDateTime.now();
        this.lote = builder.lote;
        this.dataValidade = builder.dataValidade;

        validar();
        aplicarMovimentacao();
    }

    private void validar() {
        Objects.requireNonNull(produto, "Produto não pode ser nulo");
        Objects.requireNonNull(tipo, "Tipo de movimentação não pode ser nulo");
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade da movimentação deve ser positiva");
        }
        if (produto.getCategoria() == "PERECIVEL") {
            if (lote == null || lote.isBlank()) {
                throw new IllegalArgumentException("Produto perecível deve ter lote");
            }
            if (dataValidade == null) {
                throw new IllegalArgumentException("Produto perecível deve ter data de validade");
            }
            if (dataValidade.isBefore(dataMovimentacao)) {
                throw new IllegalArgumentException("Data de validade não pode anteceder a data da movimentação");
            }
        } else {
            if (lote != null || dataValidade != null) {
                throw new IllegalArgumentException("Produto não perecível não deve ter lote ou data de validade");
            }
        }
    }

    private void aplicarMovimentacao() {
        if (tipo == "ENTRADA") {
            produto.entradaEstoque(quantidade);
        } else if (tipo == "SAIDA") {
            produto.saidaEstoque(quantidade);
        } else {
            throw new IllegalStateException("Tipo de movimentação desconhecido: " + tipo);
        }
    }


    public static class Builder {
        private Produto produto;
        private String tipo;
        private int quantidade;
        private LocalDateTime dataMovimentacao;
        private String lote;
        private LocalDateTime dataValidade;

        public Builder produto(Produto produto) {
            this.produto = produto;
            return this;
        }

        public Builder tipo(String tipo) {
            this.tipo = tipo;
            return this;
        }

        public Builder quantidade(int quantidade) {
            this.quantidade = quantidade;
            return this;
        }

        public Builder dataMovimentacao(LocalDateTime dataMovimentacao) {
            this.dataMovimentacao = dataMovimentacao;
            return this;
        }

        public Builder lote(String lote) {
            this.lote = lote;
            return this;
        }

        public Builder dataValidade(LocalDateTime dataValidade) {
            this.dataValidade = dataValidade;
            return this;
        }

        public MovimentacaoEstoque build() {
            return new MovimentacaoEstoque(this);
        }
    }
}
