package com.generation.farmacia.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.farmacia.model.Produto; // <- Corrigido aqui

public interface ProdutosRepository extends JpaRepository<Produto, Long> {

    List<Produto> findAllByNomeContainingIgnoreCase(String nome);

    List<Produto> findByPrecoGreaterThanOrderByPreco(BigDecimal preco);

    List<Produto> findByPrecoLessThanOrderByPrecoDesc(BigDecimal preco);

}
