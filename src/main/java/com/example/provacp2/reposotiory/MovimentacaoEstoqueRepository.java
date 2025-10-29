package com.example.provacp2.reposotiory;

import com.example.provacp2.model.MovimentacaoEstoque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {
    // métodos custom se necessário
}
