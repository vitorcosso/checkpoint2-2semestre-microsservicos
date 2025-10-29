package com.example.provacp2.service;

import com.example.provacp2.model.MovimentacaoEstoque;
import com.example.provacp2.model.Produto;
import com.example.provacp2.reposotiory.MovimentacaoEstoqueRepository;
import com.example.provacp2.reposotiory.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class MovimentacaotoqueService {

    private MovimentacaoEstoqueRepository movRepo;
    private ProdutoRepository produtoRepo;

    @Transactional
    public MovimentacaoEstoque registrarEntrada(String produtoId, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva para entrada");
        }

        Produto produto = produtoRepo.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado: id=" + produtoId));

        produto.estoqueAtual = produto.estoqueAtual + quantidade;
        produtoRepo.save(produto);
        var builder = new MovimentacaoEstoque.Builder();

        MovimentacaoEstoque mov = new MovimentacaoEstoque(
                builder.dataMovimentacao(LocalDateTime.now())
                        .tipo("ENTRADA")
                        .produto(produto)
                        .quantidade(quantidade)
        );


        return movRepo.save(mov);
    }

    @Transactional
    public MovimentacaoEstoque registrarSaida(String produtoId, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva para saída");
        }

        Produto produto = produtoRepo.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado: id=" + produtoId));

        if (produto.estoqueAtual < quantidade) {
            throw new RuntimeException("Estoque insuficiente para saída. Estoque atual = "
                    + produto.estoqueAtual + ", solicitado = " + quantidade);
        }

        // Se for perecível, validar data de validade
        if ("PERECÍVEL".equalsIgnoreCase(produto.categoria)) {
            if (produto.dataValidade == null || produto.dataValidade.isBefore(LocalDateTime.now().toLocalDate())) {
                throw new RuntimeException("Produto perecível vencido ou sem data de validade válida. Id = " + produtoId);
            }
        }

        // Atualizar saldo
        produto.estoqueAtual = produto.estoqueAtual - quantidade;
        produtoRepo.save(produto);

        var builder = new MovimentacaoEstoque.Builder();

        MovimentacaoEstoque mov = new MovimentacaoEstoque(
                builder.dataMovimentacao(LocalDateTime.now())
                        .tipo("SAIDA")
                        .produto(produto)
                        .quantidade(quantidade)
        );


        return movRepo.save(mov);
    }
}
