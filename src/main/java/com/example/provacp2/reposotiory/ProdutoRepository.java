package com.example.provacp2.reposotiory;

import com.example.provacp2.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, String> {
    List<Produto> findByEstoqueAtualLessThan(int quantidadeMinima);
    List<Produto> findByCategoriaAndDataCriacaoBeforeAndCategoria(String categoria, LocalDateTime data);
}
