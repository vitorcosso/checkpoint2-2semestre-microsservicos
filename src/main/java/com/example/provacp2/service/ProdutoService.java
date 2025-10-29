package com.example.provacp2.service;

import com.example.provacp2.model.Produto;
import com.example.provacp2.reposotiory.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    private ProdutoRepository produtoRepository;


    public Produto criarProduto(Produto produto) {
        validarCategoriaEDadosObrigatorios(produto);
        return produtoRepository.save(produto);
    }

    public Produto atualizarProduto(String id, Produto produto) {
        Produto existente = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id = " + id));
        validarCategoriaEDadosObrigatorios(produto);

        existente.nome = produto.nome;
        existente.categoria  = produto.categoria;
        existente.precoUnitario  = produto.precoUnitario;
        existente.quantidadeMinimaEstoque  = produto.quantidadeMinimaEstoque;
        existente.estoqueAtual = produto.estoqueAtual;

        return produtoRepository.save(existente);
    }

    public Optional<Produto> buscarPorId(String id) {
        return produtoRepository.findById(id);
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public List<Produto> listarAbaixoDoEstoqueMinimo() {
        List<Produto> todos = produtoRepository.findAll();
        return todos.stream()
                .filter(p -> p.estoqueAtual < p.quantidadeMinimaEstoque)
                .collect(Collectors.toList());
    }

    private void validarCategoriaEDadosObrigatorios(Produto produto) {
        if (produto.categoria == null || produto.categoria.isBlank()) {
            throw new RuntimeException("Categoria é obrigatória");
        }
        if (produto.nome == null || produto.nome.isBlank()) {
            throw new RuntimeException("Nome do produto é obrigatório");
        }
        if (produto.precoUnitario == null || produto.precoUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Preço deve ser maior que zero");
        }
    }
}
