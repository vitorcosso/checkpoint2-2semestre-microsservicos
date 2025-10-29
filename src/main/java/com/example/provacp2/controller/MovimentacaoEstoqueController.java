package com.example.provacp2.controller;

import com.example.provacp2.model.MovimentacaoEstoque;
import com.example.provacp2.service.MovimentacaotoqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movimentacoes")
public class MovimentacaoEstoqueController {

    private MovimentacaotoqueService movimentacaoService;


    @PostMapping("/entrada/{produtoId}")
    public ResponseEntity<MovimentacaoEstoque> registrarEntrada(
            @PathVariable String produtoId,
            @RequestParam int quantidade) {
        MovimentacaoEstoque mov = movimentacaoService.registrarEntrada(produtoId, quantidade);
        return new ResponseEntity<>(mov, HttpStatus.CREATED);
    }

    @PostMapping("/saida/{produtoId}")
    public ResponseEntity<MovimentacaoEstoque> registrarSaida(
            @PathVariable String produtoId,
            @RequestParam int quantidade) {
        MovimentacaoEstoque mov = movimentacaoService.registrarSaida(produtoId, quantidade);
        return new ResponseEntity<>(mov, HttpStatus.CREATED);
    }

    @GetMapping("/produto/{produtoId}")
    public ResponseEntity<?> listarPorProduto(@PathVariable String produtoId) {
        return ResponseEntity.ok(movimentacaoService.listarPorProduto(produtoId));
    }
}
